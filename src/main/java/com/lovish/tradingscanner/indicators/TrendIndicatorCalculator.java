package com.lovish.tradingscanner.indicators;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import com.lovish.tradingscanner.marketdata.*;

import com.lovish.tradingscanner.dto.*;
import java.util.*;

@Component
public class TrendIndicatorCalculator {

	private static final Logger log = LoggerFactory.getLogger(TrendIndicatorCalculator.class);

	private final VolatilityIndicatorCalculator volatility;

	public TrendIndicatorCalculator(VolatilityIndicatorCalculator volatility) {
		this.volatility = volatility;
	}

	public IndicatorOutputDto calculateEMA(IndicatorInputDto input, List<CandleDto> candles) {

		double ema = calculateEMAValue(candles, input.getPeriod());

		return new IndicatorOutputDto(ema);
	}

	public IndicatorOutputDto calculateSMA(IndicatorInputDto input, List<CandleDto> candles) {

		double sma = calculateSMAValue(candles, input.getPeriod());

		return new IndicatorOutputDto(sma);
	}

	public MacdOutputDto calculateMACD(List<CandleDto> candles) {

		List<Double> ema12 = calculateEMASeriesFromCandles(candles, 12);

		List<Double> ema26 = calculateEMASeriesFromCandles(candles, 26);

		int offset = ema12.size() - ema26.size();

		log.debug("--------------------------------");

		log.debug("EMA12 Series Size = {}", ema12.size());

		log.debug("EMA26 Series Size = {}", ema26.size());

		log.debug("EMA12 Last = {}", ema12.get(ema12.size() - 1));

		log.debug("EMA26 Last = {}", ema26.get(ema26.size() - 1));

		log.debug("Offset = {}", offset);

		log.debug("--------------------------------");

		List<Double> macdSeries = new ArrayList<>();

		for (int i = 0; i < ema26.size(); i++) {

			macdSeries.add(ema12.get(i + offset) - ema26.get(i));
		}

		log.debug("MACD Series Size = {}", macdSeries.size());

		log.debug("MACD Last = {}", macdSeries.get(macdSeries.size() - 1));

		List<Double> signalSeries = calculateEMASeriesFromValues(macdSeries, 9);

		log.debug("Signal Series Size = {}", signalSeries.size());

		log.debug("Signal Last = {}", signalSeries.get(signalSeries.size() - 1));

		double macdLine = macdSeries.get(macdSeries.size() - 1);

		double signalLine = signalSeries.get(signalSeries.size() - 1);

		double histogram = macdLine - signalLine;

		log.debug("--------------------------------");

		log.debug("MACD Line = {}", macdLine);

		log.debug("Signal Line = {}", signalLine);

		log.debug("Histogram = {}", histogram);

		log.debug("--------------------------------");

		return new MacdOutputDto(macdLine, signalLine, histogram);
	}

	public SuperTrendOutputDto calculateSuperTrend(SupertrendInputDto input, List<CandleDto> candles) {

		List<SuperTrendOutputDto> series = calculateSuperTrendSeries(candles, input.getAtrPeriod(),
				input.getMultiplier());

		return series.get(series.size() - 1);
	}

	public DonchianChannelsOutputDto calculateDonchianChannels(IndicatorInputDto input, List<CandleDto> candles) {

		return calculateDonchianChannelValue(candles, input.getPeriod());
	}

	private double calculateEMAValue(List<CandleDto> candles, int period) {

		List<Double> emaSeries = calculateEMASeriesFromCandles(candles, period);

		return emaSeries.get(emaSeries.size() - 1);
	}

	private double calculateSMAValue(List<CandleDto> candles, int period) {

		if (candles == null || candles.size() < period) {
			throw new RuntimeException("Not enough candles for SMA calculation");
		}

		double sum = 0;

		// Take latest period candle closes

		for (int i = candles.size() - period; i < candles.size(); i++) {

			sum += candles.get(i).getClose();
		}

		double sma = sum / period;
		return sma;
	}

	private List<Double> calculateEMASeriesFromCandles(List<CandleDto> candles, int period) {

		if (candles == null || candles.size() < period) {
			throw new RuntimeException("Not enough candles");
		}

		List<Double> emaSeries = new ArrayList<>();

		double multiplier = 2.0 / (period + 1);

		// Initial SMA
		double ema = candles.stream().limit(period).mapToDouble(CandleDto::getClose).average().orElseThrow();

		// Remaining EMA values
		for (int i = period; i < candles.size(); i++) {

			ema = candles.get(i).getClose() * multiplier + ema * (1 - multiplier);

			emaSeries.add(ema);
		}

		log.debug("EMA({})", period);

		log.debug("First EMA = {}", emaSeries.get(0));

		log.debug("Last EMA = {}", emaSeries.get(emaSeries.size() - 1));

		log.debug("Series Size = {}", emaSeries.size());

		log.debug("-----------------------------");

		return emaSeries;
	}

	private List<Double> calculateEMASeriesFromValues(List<Double> values, int period) {

		if (values == null || values.size() < period) {
			throw new RuntimeException("Not enough values for EMA calculation");
		}

		List<Double> emaSeries = new ArrayList<>();

		double multiplier = 2.0 / (period + 1);

		// Initial SMA
		double ema = values.stream().limit(period).mapToDouble(Double::doubleValue).average().orElseThrow();

		emaSeries.add(ema);

		for (int i = period; i < values.size(); i++) {

			ema = ((values.get(i) - ema) * multiplier) + ema;

			emaSeries.add(ema);
		}

		return emaSeries;
	}

	private List<SuperTrendOutputDto> calculateSuperTrendSeries(List<CandleDto> candles, int atrPeriod,
			double multiplier) {

		List<SuperTrendOutputDto> result = new ArrayList<>();

		List<Double> trSeries = calculateTrueRangeSeries(candles);

		// ATR values
		List<Double> atrSeries = new ArrayList<>();

		double atr = trSeries.stream().limit(atrPeriod).mapToDouble(Double::doubleValue).average().orElseThrow();

		atrSeries.add(atr);

		// Wilder ATR
		for (int i = atrPeriod; i < trSeries.size(); i++) {

			atr = ((atr * (atrPeriod - 1)) + trSeries.get(i)) / atrPeriod;

			atrSeries.add(atr);
		}

		double previousUpper = 0;

		double previousLower = 0;

		double previousSuperTrend = 0;

		String previousTrend = "BULLISH";

		for (int i = atrPeriod; i < candles.size(); i++) {

			CandleDto candle = candles.get(i);

			double currentATR = atrSeries.get(i - atrPeriod);

			double basicUpper = ((candle.getHigh() + candle.getLow()) / 2) + (multiplier * currentATR);

			double basicLower = ((candle.getHigh() + candle.getLow()) / 2) - (multiplier * currentATR);

			double finalUpper;

			double finalLower;

			if (i == atrPeriod) {

				finalUpper = basicUpper;

				finalLower = basicLower;

			} else {

				finalUpper = (basicUpper < previousUpper || candles.get(i - 1).getClose() > previousUpper)

						? basicUpper

						: previousUpper;

				finalLower = (basicLower > previousLower || candles.get(i - 1).getClose() < previousLower)

						? basicLower

						: previousLower;
			}

			double superTrend;

			String trend;

			if (previousSuperTrend == previousUpper) {

				if (candle.getClose() <= finalUpper) {

					superTrend = finalUpper;

					trend = "BEARISH";

				} else {

					superTrend = finalLower;

					trend = "BULLISH";

				}

			} else {

				if (candle.getClose() >= finalLower) {

					superTrend = finalLower;

					trend = "BULLISH";

				} else {

					superTrend = finalUpper;

					trend = "BEARISH";

				}
			}

			result.add(new SuperTrendOutputDto(superTrend, trend));

			previousUpper = finalUpper;

			previousLower = finalLower;

			previousSuperTrend = superTrend;

			previousTrend = trend;
		}

		return result;
	}

	private List<Double> calculateTrueRangeSeries(List<CandleDto> candles) {

		if (candles == null || candles.size() < 2) {
			throw new RuntimeException("Not enough candles to calculate True Range");
		}

		List<Double> trueRangeSeries = new ArrayList<>();

		// First candle
		double firstTR = candles.get(0).getHigh() - candles.get(0).getLow();
		trueRangeSeries.add(firstTR);

		// Remaining candles
		for (int i = 1; i < candles.size(); i++) {

			CandleDto current = candles.get(i);
			CandleDto previous = candles.get(i - 1);

			double highLow = current.getHigh() - current.getLow();

			double highPreviousClose = Math.abs(current.getHigh() - previous.getClose());

			double lowPreviousClose = Math.abs(current.getLow() - previous.getClose());

			double trueRange = Math.max(highLow, Math.max(highPreviousClose, lowPreviousClose));

			trueRangeSeries.add(trueRange);
		}

		return trueRangeSeries;
	}

	private DonchianChannelsOutputDto calculateDonchianChannelValue(List<CandleDto> candles, int period) {

		if (candles == null || candles.size() < period) {
			throw new RuntimeException("Not enough candles for Donchian Channel");
		}

		double highestHigh = Double.MIN_VALUE;
		double lowestLow = Double.MAX_VALUE;

		// Last 'period' candles only
		for (int i = candles.size() - period; i < candles.size(); i++) {

			CandleDto candle = candles.get(i);

			highestHigh = Math.max(highestHigh, candle.getHigh());

			lowestLow = Math.min(lowestLow, candle.getLow());
		}

		double middleBand = (highestHigh + lowestLow) / 2.0;

		return new DonchianChannelsOutputDto(highestHigh, middleBand, lowestLow);
	}

}