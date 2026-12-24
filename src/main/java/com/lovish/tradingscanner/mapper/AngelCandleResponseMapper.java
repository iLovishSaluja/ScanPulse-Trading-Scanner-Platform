package com.lovish.tradingscanner.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.lovish.tradingscanner.dto.AngelCandleDto;
import com.lovish.tradingscanner.dto.AngelCandleResponseDto;
import com.lovish.tradingscanner.marketdata.CandleDto;
import com.lovish.tradingscanner.marketdata.CandleResponseDto;

@Component
public class AngelCandleResponseMapper {

	private static final Logger log = LoggerFactory.getLogger(AngelCandleResponseMapper.class);

	public CandleResponseDto toCandleResponse(AngelCandleResponseDto response, String tradingSymbol, String exchange,
			String interval) {
		log.debug("========== ENTER AngelCandleResponseMapper ==========");

		if (response == null) {
			log.warn("Response is NULL");
		} else {
			log.debug("Success: {}", response.isStatus());
			log.debug("Message: {}", response.getMessage());

			if (response.getData() != null) {
				log.debug("Incoming Candle Count: {}", response.getData().size());
				log.debug("First Raw Candle: {}", response.getData().isEmpty() ? null : response.getData().get(0));
			} else {
				log.warn("Incoming Data is NULL");
			}
		}
		log.debug("========== EXIT AngelCandleResponseMapper ==========");

		List<CandleDto> candles = response.getData().stream().map(this::toCandleDto).collect(Collectors.toList());
		if (candles != null) {

		}

		return new CandleResponseDto(tradingSymbol, exchange, interval, candles);
	}

	private CandleDto toCandleDto(AngelCandleDto angelCandle) {

		return new CandleDto(angelCandle.getDate(), angelCandle.getOpen(), angelCandle.getHigh(), angelCandle.getLow(),
				angelCandle.getClose(), angelCandle.getVolume());
	}
}