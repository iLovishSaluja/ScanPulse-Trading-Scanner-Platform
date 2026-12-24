package com.lovish.tradingscanner.indicators;

import java.util.*;

import org.springframework.stereotype.Component;

import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.marketdata.CandleDto;

@Component
public class VolatilityIndicatorCalculator {

	public IndicatorOutputDto calculateATR(IndicatorInputDto input, List<CandleDto> candles) {

		double atr = calculateATRValue(candles, input.getPeriod());

		return new IndicatorOutputDto(atr);
	}

	public BollingerBandOutputDto calculateBollingerBands(IndicatorInputDto input, List<CandleDto> candles) {

		return calculateBollingerBandValue(candles, input.getPeriod());
	}

	private List<Double> calculateTrueRangeSeries(List<CandleDto> candles) {

		if (candles == null || candles.size() < 2) {
			throw new RuntimeException("Not enough candles to calculate True Range");
		}

		List<Double> trSeries = new ArrayList<>();

		// First Candle
		trSeries.add(candles.get(0).getHigh() - candles.get(0).getLow());

		// Remaining Candles
		for (int i = 1; i < candles.size(); i++) {

			CandleDto current = candles.get(i);
			CandleDto previous = candles.get(i - 1);

			double highLow = current.getHigh() - current.getLow();

			double highPrevClose = Math.abs(current.getHigh() - previous.getClose());

			double lowPrevClose = Math.abs(current.getLow() - previous.getClose());

			double trueRange = Math.max(highLow, Math.max(highPrevClose, lowPrevClose));

			trSeries.add(trueRange);
		}

		return trSeries;
	}

	private double calculateATRValue(List<CandleDto> candles, int period) {

		List<Double> trSeries = calculateTrueRangeSeries(candles);

		if (trSeries.size() < period) {
			throw new RuntimeException("Not enough candles for ATR");
		}

		// Initial ATR = SMA
		double atr = trSeries.stream().limit(period).mapToDouble(Double::doubleValue).average().orElseThrow();

		// Wilder's Smoothing
		for (int i = period; i < trSeries.size(); i++) {

			atr = ((atr * (period - 1)) + trSeries.get(i)) / period;
		}

		return atr;
	}

	private BollingerBandOutputDto calculateBollingerBandValue(List<CandleDto> candles, int period) {

		if (candles == null || candles.size() < period) {
			throw new RuntimeException("Not enough candles for Bollinger Bands");
		}

		// Middle Band (SMA)
		double middleBand = calculateSMAValue(candles, period);

		// Variance
		double variance = 0;

		for (int i = candles.size() - period; i < candles.size(); i++) {

			double close = candles.get(i).getClose();

			variance += Math.pow(close - middleBand, 2);
		}

		variance /= period;

		// Standard Deviation
		double standardDeviation = Math.sqrt(variance);

		// TradingView Default Multiplier = 2
		double upperBand = middleBand + (2.0 * standardDeviation);

		double lowerBand = middleBand - (2.0 * standardDeviation);

		return new BollingerBandOutputDto(upperBand, middleBand, lowerBand);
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
}
