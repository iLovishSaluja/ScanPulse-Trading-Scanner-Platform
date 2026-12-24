package com.lovish.tradingscanner.scannerEngine;

import com.lovish.tradingscanner.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.exception.*;
import com.lovish.tradingscanner.marketdata.*;
import java.util.*;

@Service
public class ConditionEvaluatorImpl implements ConditionEvaluator {

	private static final Logger log = LoggerFactory.getLogger(ConditionEvaluatorImpl.class);

	private final IndicatorService indicatorService;

	public ConditionEvaluatorImpl(IndicatorService indicatorService) {
		this.indicatorService = indicatorService;
	}

	public boolean evaluate(StockInfo stock, ConditionDto condition) {
		validateStock(stock);

		if (condition == null) {

			throw new InvalidConditionException("Condition cannot be null.");
		}

		IndicatorInputDto input = null;
		Double leftValue = null;
		Double rightValue = null;

		// ================= 1. LEFT SIDE EVALUATION =================

		String leftIndicator = condition.getLeftIndicator().toUpperCase();

		if (leftIndicator.equals("OPEN") || leftIndicator.equals("HIGH") || leftIndicator.equals("LOW")
				|| leftIndicator.equals("CLOSE") || leftIndicator.equals("VOLUME")) {

			leftValue = getPriceFieldValue(stock, condition, leftIndicator);

		} else {
			input = buildIndicatorInput(stock, condition);

			switch (leftIndicator) {

			case "EMA" -> leftValue = indicatorService.calculateEMA(input).getValue();

			case "SMA" -> leftValue = indicatorService.calculateSMA(input).getValue();

			case "RSI" -> leftValue = indicatorService.calculateRSI(input).getValue();

			case "ATR" -> leftValue = indicatorService.calculateATR(input).getValue();

			case "VWAP" -> leftValue = indicatorService.calculateVWAP(input).getValue();

			case "VOLUME_SMA" -> leftValue = indicatorService.calculateVolumeSMA(input).getValue();

			case "CCI" -> leftValue = indicatorService.calculateCCI(input).getValue();

			case "WILLIAMS_R" -> leftValue = indicatorService.calculateWilliamsR(input).getValue();

			case "MACD_LINE" -> leftValue = indicatorService.calculateMACD(input).getMacLine();

			case "MACD_SIGNAL" -> leftValue = indicatorService.calculateMACD(input).getSignalLine();

			case "MACD_HISTOGRAM" -> leftValue = indicatorService.calculateMACD(input).getHistogram();

			case "BOLLINGER_UPPER" -> leftValue = indicatorService.calculateBollingerBands(input).getUpperBand();

			case "BOLLINGER_MIDDLE" -> leftValue = indicatorService.calculateBollingerBands(input).getMiddleBand();

			case "BOLLINGER_LOWER" -> leftValue = indicatorService.calculateBollingerBands(input).getLowerBand();

			case "DONCHIAN_UPPER" -> leftValue = indicatorService.calculateDonchianChannels(input).getUpperBand();

			case "DONCHIAN_MIDDLE" -> leftValue = indicatorService.calculateDonchianChannels(input).getMiddleBand();

			case "DONCHIAN_LOWER" -> leftValue = indicatorService.calculateDonchianChannels(input).getLowerBand();

			case "SUPERTREND" -> {
				SupertrendInputDto stInput = new SupertrendInputDto();

				stInput.setExchange(input.getExchange());
				stInput.setTradingSymbol(input.getTradingSymbol());
				stInput.setSymbolToken(input.getSymbolToken());
				stInput.setInterval(input.getInterval());

				stInput.setPeriod(condition.getLeftPeriod());
				stInput.setAtrPeriod(condition.getAtrPeriod());
				stInput.setMultiplier(condition.getMultiplier());

				leftValue = indicatorService.calculateSuperTrend(stInput).getSuperTrend();
			}

			default -> throw new InvalidConditionException("Unsupported indicator : " + condition.getLeftIndicator());
			}
		}

		// ================= 2. RIGHT SIDE EVALUATION =================

		if ("VALUE".equalsIgnoreCase(condition.getRightType())) {

			rightValue = condition.getRightValue();

		} else {

			String rightIndicator = condition.getRightIndicator().toUpperCase();

			if (rightIndicator.equals("OPEN") || rightIndicator.equals("HIGH") || rightIndicator.equals("LOW")
					|| rightIndicator.equals("CLOSE") || rightIndicator.equals("VOLUME")) {

				rightValue = getPriceFieldValue(stock, condition, rightIndicator);

			} else {

				IndicatorInputDto rightInput = new IndicatorInputDto(stock.getExchange(), stock.getTradingSymbol(),
						stock.getSymbolToken(), condition.getTimeframe(), condition.getRightPeriod());

				switch (rightIndicator) {

				case "EMA" -> rightValue = indicatorService.calculateEMA(rightInput).getValue();

				case "SMA" -> rightValue = indicatorService.calculateSMA(rightInput).getValue();

				case "RSI" -> rightValue = indicatorService.calculateRSI(rightInput).getValue();

				case "ATR" -> rightValue = indicatorService.calculateATR(rightInput).getValue();

				case "VWAP" -> rightValue = indicatorService.calculateVWAP(rightInput).getValue();

				case "VOLUME_SMA" -> rightValue = indicatorService.calculateVolumeSMA(rightInput).getValue();

				case "CCI" -> rightValue = indicatorService.calculateCCI(rightInput).getValue();

				case "WILLIAMS_R" -> rightValue = indicatorService.calculateWilliamsR(rightInput).getValue();

				case "MACD_LINE" -> rightValue = indicatorService.calculateMACD(rightInput).getMacLine();

				case "MACD_SIGNAL" -> rightValue = indicatorService.calculateMACD(rightInput).getSignalLine();

				case "MACD_HISTOGRAM" -> rightValue = indicatorService.calculateMACD(rightInput).getHistogram();

				case "BOLLINGER_UPPER" ->
					rightValue = indicatorService.calculateBollingerBands(rightInput).getUpperBand();

				case "BOLLINGER_MIDDLE" ->
					rightValue = indicatorService.calculateBollingerBands(rightInput).getMiddleBand();

				case "BOLLINGER_LOWER" ->
					rightValue = indicatorService.calculateBollingerBands(rightInput).getLowerBand();

				case "DONCHIAN_UPPER" ->
					rightValue = indicatorService.calculateDonchianChannels(rightInput).getUpperBand();

				case "DONCHIAN_MIDDLE" ->
					rightValue = indicatorService.calculateDonchianChannels(rightInput).getMiddleBand();

				case "DONCHIAN_LOWER" ->
					rightValue = indicatorService.calculateDonchianChannels(rightInput).getLowerBand();

				case "SUPERTREND" -> {
					SupertrendInputDto stInput = new SupertrendInputDto();

					stInput.setExchange(stock.getExchange());
					stInput.setTradingSymbol(stock.getTradingSymbol());
					stInput.setSymbolToken(stock.getSymbolToken());
					stInput.setInterval(condition.getTimeframe());

					stInput.setPeriod(condition.getRightPeriod());
					stInput.setAtrPeriod(condition.getAtrPeriod());
					stInput.setMultiplier(condition.getMultiplier());

					rightValue = indicatorService.calculateSuperTrend(stInput).getSuperTrend();
				}

				default -> throw new InvalidConditionException("Unsupported right indicator : " + rightIndicator);
				}
			}
		}

		// ================= 3. FINAL COMPARISON =================

		boolean result = compare(leftValue, condition.getOperator(), rightValue);

		log.debug("Condition evaluated for {}: {} {} {} -> {}", stock.getTradingSymbol(), leftValue,
				condition.getOperator(), rightValue, result);

		return result;

	}

	private boolean compare(double actualValue, String operator, double expectedValue) {

		if (operator == null || operator.isBlank()) {
			throw new InvalidConditionException("Operator cannot be empty.");
		}

		return switch (operator.trim().toUpperCase()) {

		case "GREATER_THAN", ">" -> actualValue > expectedValue;

		case "LESS_THAN", "<" -> actualValue < expectedValue;

		case "GREATER_THAN_OR_EQUAL", ">=" -> actualValue >= expectedValue;

		case "LESS_THAN_OR_EQUAL", "<=" -> actualValue <= expectedValue;

		case "EQUAL", "EQUAL_TO", "==" -> actualValue == expectedValue;

		case "NOT_EQUAL", "NOT_EQUAL_TO", "!=" -> actualValue != expectedValue;

		default -> throw new InvalidConditionException("Unsupported operator : " + operator);
		};
	}

	private IndicatorInputDto buildIndicatorInput(StockInfo stock, ConditionDto condition) {

		return new IndicatorInputDto(stock.getExchange(), stock.getTradingSymbol(), stock.getSymbolToken(),
				condition.getTimeframe(), condition.getLeftPeriod());
	}

	private Double getPriceFieldValue(StockInfo stock, ConditionDto condition, String field) {

		CandleResponseDto response = indicatorService.fetchHistoricalCandles(stock.getExchange(),
				stock.getTradingSymbol(), stock.getSymbolToken(), condition.getTimeframe(), 1);

		List<CandleDto> candles = response.getCandles();

		if (candles.isEmpty()) {
			log.warn("No historical candles found for {}:{}", stock.getExchange(), stock.getTradingSymbol());
			throw new HistoricalDataNotFoundException("No candles found");
		}

		CandleDto latest = candles.get(candles.size() - 1);

		switch (field.toUpperCase()) {

		case "OPEN":
			return latest.getOpen();

		case "HIGH":
			return latest.getHigh();

		case "LOW":
			return latest.getLow();

		case "CLOSE":
			return latest.getClose();

		case "VOLUME":
			return (double) latest.getVolume();

		default:
			throw new InvalidConditionException("Invalid price field : " + field);
		}
	}

	private void validateStock(StockInfo stock) {

		if (stock == null) {

			throw new InvalidIndicatorInputException("Stock cannot be null.");
		}

		if (stock.getExchange() == null || stock.getExchange().isBlank()) {

			throw new InvalidIndicatorInputException("Exchange missing for stock.");
		}

		if (stock.getTradingSymbol() == null || stock.getTradingSymbol().isBlank()) {

			throw new InvalidIndicatorInputException("Trading symbol missing for stock.");
		}

		if (stock.getSymbolToken() == null || stock.getSymbolToken().isBlank()) {

			throw new InvalidIndicatorInputException(
					"Symbol token missing for " + stock.getExchange() + ":" + stock.getTradingSymbol());
		}
	}

}