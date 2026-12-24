package com.lovish.tradingscanner.indicators;

import java.util.*;

import org.springframework.stereotype.Component;
import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.marketdata.CandleDto;

@Component
public class VolumeIndicatorCalculator {

	public IndicatorOutputDto calculateVWAP(IndicatorInputDto input, List<AngelCandleDto> candles) {

		double vwap = calculateVWAPValue(candles);

		return new IndicatorOutputDto(vwap);
	}

	public IndicatorOutputDto calculateVolumeSMA(IndicatorInputDto input, List<CandleDto> candles) {

		double volumeSMA = calculateVolumeSMAValue(candles, input.getPeriod());

		return new IndicatorOutputDto(volumeSMA);
	}

	private double calculateVWAPValue(List<AngelCandleDto> candles) {

		if (candles == null || candles.isEmpty()) {
			throw new RuntimeException("Not enough candles for VWAP calculation");
		}

		double cumulativeTPVolume = 0;

		double cumulativeVolume = 0;

		for (AngelCandleDto candle : candles) {

			double typicalPrice = (candle.getHigh() + candle.getLow() + candle.getClose()) / 3.0;

			double volume = candle.getVolume();

			cumulativeTPVolume += typicalPrice * volume;

			cumulativeVolume += volume;
		}

		if (cumulativeVolume == 0) {
			throw new RuntimeException("Volume cannot be zero");
		}

		return cumulativeTPVolume / cumulativeVolume;
	}

	private double calculateVolumeSMAValue(List<CandleDto> candles, int period) {

		if (candles == null || candles.size() < period) {
			throw new RuntimeException("Not enough candles for Volume SMA calculation");
		}

		double sum = 0;

		for (int i = candles.size() - period; i < candles.size(); i++) {

			System.out.println(candles.get(i).getVolume());
			sum += candles.get(i).getVolume();

		}

		return sum / period;
	}
}
