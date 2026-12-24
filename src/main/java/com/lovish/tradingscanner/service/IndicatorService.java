
package com.lovish.tradingscanner.service;

import com.lovish.tradingscanner.marketdata.*;
import com.lovish.tradingscanner.mapper.*;
import com.lovish.tradingscanner.indicators.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.lovish.tradingscanner.client.*;
import com.lovish.tradingscanner.dto.*;

import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.LocalDate;

import com.lovish.tradingscanner.enums.*;
import com.lovish.tradingscanner.exception.*;

@Service
public class IndicatorService {

	private static final Logger log = LoggerFactory.getLogger(IndicatorService.class);

	private final AngelApiClient angelApiClient;
	private final TrendIndicatorCalculator trendIndicatorCalculator;
	private final DateRangeCalculator dateRangeCalculator;
	private final VolatilityIndicatorCalculator volatilityIndicatorCalculator;
	private final VolumeIndicatorCalculator volumeIndicatorCalculator;
	private final MomentumIndicatorCalculator momentumIndicatorCalculator;
	private final AngelCandleResponseMapper angelCandleResponseMapper;

	public IndicatorService(AngelApiClient angelApiClient, TrendIndicatorCalculator trendIndicatorCalculator,
			MomentumIndicatorCalculator momentumIndicatorCalculator,
			VolumeIndicatorCalculator volumeIndicatorCalculator,
			VolatilityIndicatorCalculator volatilityIndicatorCalculator, DateRangeCalculator dateRangeCalculator,
			AngelCandleResponseMapper angelCandleResponseMapper) {

		this.angelApiClient = angelApiClient;
		this.trendIndicatorCalculator = trendIndicatorCalculator;
		this.momentumIndicatorCalculator = momentumIndicatorCalculator;
		this.volumeIndicatorCalculator = volumeIndicatorCalculator;
		this.volatilityIndicatorCalculator = volatilityIndicatorCalculator;
		this.dateRangeCalculator = dateRangeCalculator;
		this.angelCandleResponseMapper = angelCandleResponseMapper;
	}

	public IndicatorOutputDto calculateEMA(IndicatorInputDto input) {

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return trendIndicatorCalculator.calculateEMA(input, response.getCandles());
	}

	public IndicatorOutputDto calculateSMA(IndicatorInputDto input) {

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return trendIndicatorCalculator.calculateSMA(input, response.getCandles());
	}

	public MacdOutputDto calculateMACD(IndicatorInputDto input) {

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return trendIndicatorCalculator.calculateMACD(response.getCandles());
	}

	public IndicatorOutputDto calculateATR(IndicatorInputDto input) {

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return volatilityIndicatorCalculator.calculateATR(input, response.getCandles());
	}

	public SuperTrendOutputDto calculateSuperTrend(SupertrendInputDto input) {

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return trendIndicatorCalculator.calculateSuperTrend(input, response.getCandles());
	}

	public DonchianChannelsOutputDto calculateDonchianChannels(IndicatorInputDto input) {

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return trendIndicatorCalculator.calculateDonchianChannels(input, response.getCandles());
	}

	public BollingerBandOutputDto calculateBollingerBands(IndicatorInputDto input) {

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return volatilityIndicatorCalculator.calculateBollingerBands(input, response.getCandles());
	}

	public IndicatorOutputDto calculateVWAP(IndicatorInputDto input) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

		LocalDate tradingDate = LocalDate.now();

		AngelCandleResponseDto candleResponse = null;

		// Search maximum previous 10 days
		for (int attempts = 0; attempts < 10; attempts++) {

			LocalDateTime from = tradingDate.atTime(9, 15);

			LocalDateTime to;

			// Today
			if (tradingDate.equals(LocalDate.now())) {

				LocalTime now = LocalTime.now();

				if (now.isBefore(LocalTime.of(9, 15))) {

					tradingDate = tradingDate.minusDays(1);
					continue;
				}

				if (now.isAfter(LocalTime.of(15, 30))) {

					to = tradingDate.atTime(15, 30);

				} else {

					to = LocalDateTime.now();
				}

			} else {

				to = tradingDate.atTime(15, 30);
			}

			AngelCandleRequestDto candleRequest = new AngelCandleRequestDto(input.getExchange(), input.getSymbolToken(),
					input.getInterval().toString(), from.format(formatter), to.format(formatter));

			if (input.getInterval().getMinutes() > Timeframe.ONE_HOUR.getMinutes()) {

				throw new InvalidIndicatorInputException("VWAP is an intraday indicator. Supported intervals are: "
						+ "ONE_MINUTE, THREE_MINUTE, FIVE_MINUTE, " + "FIFTEEN_MINUTE, THIRTY_MINUTE and ONE_HOUR.");
			}

			candleResponse = angelApiClient.getHistoricalCandles(candleRequest);

			if (candleResponse.getData() != null && !candleResponse.getData().isEmpty()) {

				break;
			}

			tradingDate = tradingDate.minusDays(1);
		}

		if (candleResponse == null || candleResponse.getData() == null || candleResponse.getData().isEmpty()) {

			throw new RuntimeException("Unable to fetch VWAP candles.");
		}

		return volumeIndicatorCalculator.calculateVWAP(input, candleResponse.getData());
	}

	public IndicatorOutputDto calculateVolumeSMA(IndicatorInputDto input) {

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return volumeIndicatorCalculator.calculateVolumeSMA(input, response.getCandles());
	}

	public IndicatorOutputDto calculateRSI(IndicatorInputDto input) {

		int period = input.getPeriod() <= 0 ? 14 : input.getPeriod();

		IndicatorInputDto updatedInput = new IndicatorInputDto(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), period);

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return momentumIndicatorCalculator.calculateRSI(updatedInput, response.getCandles());
	}

	public IndicatorOutputDto calculateCCI(IndicatorInputDto input) {

		int period = input.getPeriod() <= 0 ? 20 : input.getPeriod();

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return momentumIndicatorCalculator.calculateCCI(period, response.getCandles());
	}

	public IndicatorOutputDto calculateWilliamsR(IndicatorInputDto input) {

		int period = input.getPeriod() <= 0 ? 14 : input.getPeriod();

		CandleResponseDto response = fetchHistoricalCandles(input.getExchange(), input.getTradingSymbol(),
				input.getSymbolToken(), input.getInterval(), input.getPeriod());

		return momentumIndicatorCalculator.calculateWilliamsR(period, response.getCandles());
	}

	public CandleResponseDto fetchHistoricalCandles(String exchange, String tradingSymbol, String symbolToken,
			Timeframe timeframe, int period) {

		log.info("Fetching historical candles | exchange={} symbol={} timeframe={} period={}", exchange, tradingSymbol,
				timeframe, period);

		// --------------------------------------------------
		// VALIDATION
		// --------------------------------------------------

		if (exchange == null || exchange.isBlank()) {

			throw new InvalidIndicatorInputException("Exchange is missing for " + tradingSymbol);
		}

		if (tradingSymbol == null || tradingSymbol.isBlank()) {

			throw new InvalidIndicatorInputException("Trading symbol is missing.");
		}

		if (symbolToken == null || symbolToken.isBlank()) {

			throw new InvalidIndicatorInputException("Symbol token is missing for " + exchange + ":" + tradingSymbol);
		}

		if (timeframe == null) {

			throw new InvalidIndicatorInputException("Timeframe is missing for " + tradingSymbol);
		}

		if (period <= 0) {

			throw new InvalidIndicatorInputException("Period must be greater than zero.");
		}

		// --------------------------------------------------
		// DATE RANGE
		// --------------------------------------------------

		DateRangeDto range = dateRangeCalculator.calculateDateRange(timeframe, period);

		log.debug("Historical candle date range | symbol={} from={} to={}", tradingSymbol, range.getFromDate(),
				range.getToDate());

		// --------------------------------------------------
		// IMPORTANT:
		// USE ACTUAL TOKEN FROM MONGODB
		// --------------------------------------------------

		AngelCandleRequestDto request = new AngelCandleRequestDto(exchange.trim().toUpperCase(), symbolToken.trim(),
				timeframe.name(), range.getFromDate(), range.getToDate());

		log.debug("Angel historical candle request prepared | exchange={} symbol={} interval={} from={} to={}",
				request.getExchange(), tradingSymbol, request.getInterval(), request.getFromdate(),
				request.getTodate());

		// --------------------------------------------------
		// CALL ANGEL
		// --------------------------------------------------

		AngelCandleResponseDto response = angelApiClient.getHistoricalCandles(request);

		if (response == null) {

			log.warn("Historical candle API returned null response | exchange={} symbol={} timeframe={}", exchange,
					tradingSymbol, timeframe);

			throw new HistoricalDataNotFoundException("Null historical response for " + exchange + ":" + tradingSymbol);
		}

		if (response.getData() == null || response.getData().isEmpty()) {

			log.warn("No historical candles returned | exchange={} symbol={} timeframe={}", exchange, tradingSymbol,
					timeframe);

			throw new HistoricalDataNotFoundException(
					"No historical candles found for " + exchange + ":" + tradingSymbol + " [" + timeframe + "]");
		}

		log.debug("Historical candles received | exchange={} symbol={} count={}", exchange, tradingSymbol,
				response.getData().size());

		// --------------------------------------------------
		// MAP RESPONSE
		// --------------------------------------------------

		CandleResponseDto dto = angelCandleResponseMapper.toCandleResponse(response, tradingSymbol, exchange,
				timeframe.name());

		if (dto == null || dto.getCandles() == null || dto.getCandles().isEmpty()) {

			throw new HistoricalDataNotFoundException(
					"No usable candles after mapping for " + exchange + ":" + tradingSymbol);
		}

		log.debug("Historical candles mapped successfully | exchange={} symbol={} count={}", exchange, tradingSymbol,
				dto.getCandles().size());

		return dto;
	}

}
