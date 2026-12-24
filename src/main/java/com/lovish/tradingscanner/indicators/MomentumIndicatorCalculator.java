package com.lovish.tradingscanner.indicators;

import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.marketdata.*;
import java.util.*;

import org.springframework.stereotype.Component;

@Component
public class MomentumIndicatorCalculator {

	public IndicatorOutputDto calculateRSI(IndicatorInputDto input, List<CandleDto> candles) {

		int period = input.getPeriod() <= 0 ? 14 : input.getPeriod();

		double rsi = calculateRSIValue(candles, period);

		return new IndicatorOutputDto(rsi);
	}

	public IndicatorOutputDto calculateCCI(int period, List<CandleDto> candles) {

		double cci = calculateCCIValue(candles, period);

		return new IndicatorOutputDto(cci);
	}

	public IndicatorOutputDto calculateWilliamsR(int period, List<CandleDto> candles) {

		double williamsR = calculateWilliamsRValue(candles, period);

		return new IndicatorOutputDto(williamsR);
	}

	private double calculateRSIValue(List<CandleDto> candles, int period) {

		if (candles == null || candles.size() < period + 1) {
			throw new RuntimeException("Not enough candles for RSI calculation");
		}

		double gain = 0;
		double loss = 0;

		// Initial Average Gain/Loss
		for (int i = 1; i <= period; i++) {

			double change = candles.get(i).getClose() - candles.get(i - 1).getClose();

			if (change > 0) {

				gain += change;

			} else {

				loss += Math.abs(change);
			}
		}

		double avgGain = gain / period;
		double avgLoss = loss / period;

		// Wilder Smoothing
		for (int i = period + 1; i < candles.size(); i++) {

			double change = candles.get(i).getClose() - candles.get(i - 1).getClose();

			double currentGain = 0;
			double currentLoss = 0;

			if (change > 0) {

				currentGain = change;

			} else {

				currentLoss = Math.abs(change);
			}

			avgGain = ((avgGain * (period - 1)) + currentGain) / period;

			avgLoss = ((avgLoss * (period - 1)) + currentLoss) / period;
		}

		if (avgLoss == 0) {
			return 100;
		}

		double rs = avgGain / avgLoss;

		return 100 - (100 / (1 + rs));
	}

	private double calculateCCIValue(List<CandleDto> candles, int period) {

		if (candles == null || candles.size() < period) {
			throw new RuntimeException("Not enough candles for CCI calculation");
		}

		List<Double> typicalPrices = new ArrayList<>();

		for (int i = candles.size() - period; i < candles.size(); i++) {

			CandleDto candle = candles.get(i);

			double tp = (candle.getHigh() + candle.getLow() + candle.getClose()) / 3.0;

			typicalPrices.add(tp);
		}

		double sma = typicalPrices.stream().mapToDouble(Double::doubleValue).average().orElseThrow();

		double meanDeviation = 0;

		for (double tp : typicalPrices) {

			meanDeviation += Math.abs(tp - sma);

		}

		meanDeviation /= period;

		if (meanDeviation == 0) {
			return 0;
		}

		double currentTP = typicalPrices.get(typicalPrices.size() - 1);

		return (currentTP - sma) / (0.015 * meanDeviation);
	}

	private double calculateWilliamsRValue(List<CandleDto> candles, int period) {

		if (candles == null || candles.size() < period) {
			throw new RuntimeException("Not enough candles for Williams %R calculation");
		}

		double highestHigh = Double.MIN_VALUE;
		double lowestLow = Double.MAX_VALUE;

		for (int i = candles.size() - period; i < candles.size(); i++) {

			CandleDto candle = candles.get(i);

			highestHigh = Math.max(highestHigh, candle.getHigh());

			lowestLow = Math.min(lowestLow, candle.getLow());
		}

		double close = candles.get(candles.size() - 1).getClose();

		if (highestHigh == lowestLow) {
			return 0;
		}

		return ((highestHigh - close) / (highestHigh - lowestLow)) * -100;
	}
}
