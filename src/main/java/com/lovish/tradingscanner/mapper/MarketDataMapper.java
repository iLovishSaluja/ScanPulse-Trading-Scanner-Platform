package com.lovish.tradingscanner.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.lovish.tradingscanner.dto.AngelCandleDto;
import com.lovish.tradingscanner.dto.AngelCandleResponseDto;
import com.lovish.tradingscanner.marketdata.CandleDto;
import com.lovish.tradingscanner.marketdata.CandleResponseDto;

@Component
public class MarketDataMapper {

	public CandleResponseDto toCandleResponse(AngelCandleResponseDto angelResponse, String tradingSymbol,
			String exchange, String timeframe) {

		List<CandleDto> candles = new ArrayList<>();

		if (angelResponse.getData() != null) {

			for (AngelCandleDto angel : angelResponse.getData()) {

				candles.add(new CandleDto(angel.getDate(), angel.getOpen(), angel.getHigh(), angel.getLow(),
						angel.getClose(), angel.getVolume()));
			}
		}

		return new CandleResponseDto(tradingSymbol, exchange, timeframe, candles);
	}
}