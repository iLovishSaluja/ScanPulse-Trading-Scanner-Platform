package com.lovish.tradingscanner.scannerEngine;

import com.lovish.tradingscanner.broker.BrokerClient;
import java.util.HashMap;
import java.util.Map;
import com.lovish.tradingscanner.scanner.ScannerResultDto;
import com.lovish.tradingscanner.scanner.ScannerRequestDto;
import com.lovish.tradingscanner.scanner.ScannerEngineRequestDto;
import com.lovish.tradingscanner.scanner.ScannerEngineResponseDto;
import com.lovish.tradingscanner.scanner.ScannerMatchDto;
import java.util.ArrayList;
import com.lovish.tradingscanner.exception.*;
import java.util.List;
import com.lovish.tradingscanner.dto.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.lovish.tradingscanner.enums.*;
import com.lovish.tradingscanner.entity.StockMaster;
import com.lovish.tradingscanner.enums.StockUniverse;

@Service
public class ScannerEngineImpl implements ScannerEngine {

	private static final Logger log = LoggerFactory.getLogger(ScannerEngineImpl.class);

	private final UniverseLoader universeLoader;
	private final ConditionEvaluator conditionEvaluator;
	private final BrokerClient brokerClient;

	public ScannerEngineImpl(UniverseLoader universeLoader, ConditionEvaluator conditionEvaluator,
			BrokerClient brokerClient) {

		this.universeLoader = universeLoader;
		this.conditionEvaluator = conditionEvaluator;
		this.brokerClient = brokerClient;
	}

	@Override
	public ScannerResultDto executeScanner(ScannerRequestDto request) {

		validateScannerRequest(request);

		List<StockInfo> stocks = universeLoader.loadStocks(request.getUniverse());

		List<StockInfo> matched = new ArrayList<>();

		int successfulEvaluations = 0;
		int skippedStocks = 0;

		log.info("Starting scanner execution for universe: {} with {} stocks and {} conditions", request.getUniverse(),
				stocks.size(), request.getConditions().size());

		for (StockInfo stock : stocks) {

			try {

				boolean stockMatched = true;

				for (ConditionDto condition : request.getConditions()) {

					boolean result = conditionEvaluator.evaluate(stock, condition);

					if (!result) {
						stockMatched = false;
						break;
					}
				}

				successfulEvaluations++;

				if (stockMatched) {
					matched.add(stock);
				}

			} catch (Exception e) {

				skippedStocks++;

				log.warn("Skipping stock {} due to evaluation failure: {}", safeStockIdentity(stock), e.getMessage());

			} finally {

				try {

					Thread.sleep(1000);

				} catch (InterruptedException e) {

					Thread.currentThread().interrupt();
					break;
				}
			}
		}

		ScannerResultDto response = new ScannerResultDto();

		response.setTotalStocksChecked(stocks.size());

		response.setMatchedStocks(matched.size());

		response.setStocks(matched);

		log.info(
				"Scanner execution completed. Universe: {}, Total stocks: {}, Successfully evaluated: {}, "
						+ "Skipped: {}, Matched: {}",
				request.getUniverse(), stocks.size(), successfulEvaluations, skippedStocks, matched.size());

		return response;
	}

	@Override
	public ScannerEngineResponseDto scan(ScannerEngineRequestDto request) {

		validateRequest(request);

		List<StockInfo> stocks = universeLoader.loadStocks(request.getUniverse());

		List<ScannerMatchDto> matches = new ArrayList<>();

		int successfulEvaluations = 0;
		int skippedStocks = 0;

		log.info("Starting scanner '{}' for universe: {} with {} stocks and {} conditions", request.getScannerName(),
				request.getUniverse(), stocks.size(), request.getConditions().size());

		// ============================================================
		// 1. EVALUATE CONDITIONS
		// ============================================================

		List<StockInfo> matchedStocks = new ArrayList<>();

		for (StockInfo stock : stocks) {

			try {

				boolean matched;

				if (request.getConditionMatchType() == ConditionMatchType.ALL) {

					matched = matchAllConditions(stock, request.getConditions());

				} else {

					matched = matchAnyCondition(stock, request.getConditions());
				}

				successfulEvaluations++;

				if (matched) {
					matchedStocks.add(stock);
				}

			} catch (Exception e) {

				skippedStocks++;

				log.warn("Skipping stock {} due to evaluation failure: {}", safeStockIdentity(stock), e.getMessage());

				continue;
			}
		}

		// ============================================================
		// 2. FETCH MARKET DATA FOR MATCHED STOCKS
		// ============================================================

		Map<String, MarketQuoteDataDto> marketQuotes = fetchMarketQuotes(matchedStocks);

		// ============================================================
		// 3. BUILD FINAL MATCH RESULTS
		// ============================================================

		for (StockInfo stock : matchedStocks) {

			MarketQuoteDataDto quote = marketQuotes.get(buildQuoteKey(stock.getExchange(), stock.getSymbolToken()));

			matches.add(buildScannerMatch(stock, quote));
		}

		// ============================================================
		// 4. BUILD RESPONSE
		// ============================================================

		ScannerEngineResponseDto response = new ScannerEngineResponseDto();

		response.setScannerName(request.getScannerName());
		response.setUniverse(request.getUniverse());

		response.setTotalStocksScanned(stocks.size());

		response.setMatchedStocks(matches.size());

		response.setMatches(matches);

		log.info(
				"Scanner '{}' completed. Universe: {}, Total stocks: {}, Successfully evaluated: {}, "
						+ "Skipped: {}, Matched: {}",
				request.getScannerName(), request.getUniverse(), stocks.size(), successfulEvaluations, skippedStocks,
				matches.size());

		return response;
	}

	private boolean matchAllConditions(StockInfo stock, List<ConditionDto> conditions) {

		for (ConditionDto condition : conditions) {

			boolean result = conditionEvaluator.evaluate(stock, condition);

			if (!result) {
				return false;
			}
		}

		return true;
	}

	private boolean matchAnyCondition(StockInfo stock, List<ConditionDto> conditions) {

		for (ConditionDto condition : conditions) {

			boolean result = conditionEvaluator.evaluate(stock, condition);

			if (result) {
				return true;
			}
		}

		return false;
	}

	private void validateRequest(ScannerEngineRequestDto request) {

		if (request == null) {
			throw new InvalidConditionException("Scanner request cannot be null.");
		}

		if (request.getUniverse() == null) {
			throw new InvalidConditionException("Stock universe is required.");
		}

		if (request.getConditions() == null || request.getConditions().isEmpty()) {
			throw new InvalidConditionException("At least one scanning condition is required.");
		}

		if (request.getConditionMatchType() == null) {
			throw new InvalidConditionException("Condition match type is required.");
		}
	}

	private ScannerMatchDto buildScannerMatch(StockInfo stock, MarketQuoteDataDto quote) {

		ScannerMatchDto match = new ScannerMatchDto();

		match.setTradingSymbol(stock.getTradingSymbol());

		match.setCompanyName(stock.getCompanyName());

		if (quote != null) {

			match.setLastPrice(quote.getLtp());

			match.setChangePercent(quote.getPercentChange());

			match.setVolume(quote.getTradeVolume());

		} else {

			// Market data unavailable for this stock.
			match.setLastPrice(null);

			match.setChangePercent(null);

			match.setVolume(null);
		}

		return match;
	}

	private void validateScannerRequest(ScannerRequestDto request) {

		if (request == null) {

			throw new InvalidConditionException("Scanner request cannot be null.");
		}

		if (request.getUniverse() == null) {

			throw new InvalidConditionException("Stock universe is required.");
		}

		if (request.getConditions() == null || request.getConditions().isEmpty()) {

			throw new InvalidConditionException("At least one scanning condition is required.");
		}
	}

	private String safeStockIdentity(StockInfo stock) {

		if (stock == null) {
			return "NULL_STOCK";
		}

		return String.valueOf(stock.getExchange()) + ":" + String.valueOf(stock.getTradingSymbol()) + ":"
				+ String.valueOf(stock.getSymbolToken());
	}

	private Map<String, MarketQuoteDataDto> fetchMarketQuotes(List<StockInfo> matchedStocks) {

		Map<String, MarketQuoteDataDto> result = new HashMap<>();

		if (matchedStocks == null || matchedStocks.isEmpty()) {
			return result;
		}

		Map<String, List<String>> exchangeTokens = new HashMap<>();

		for (StockInfo stock : matchedStocks) {

			if (stock.getExchange() == null || stock.getSymbolToken() == null || stock.getSymbolToken().isBlank()) {

				continue;
			}

			exchangeTokens.computeIfAbsent(stock.getExchange(), key -> new ArrayList<>()).add(stock.getSymbolToken());
		}

		MarketQuoteRequestDto request = new MarketQuoteRequestDto();

		request.setMode("FULL");

		request.setExchangeTokens(exchangeTokens);

		try {

			MarketQuoteResponseDto response = brokerClient.getMarketQuote(request);

			if (response == null || !response.isStatus() || response.getData() == null
					|| response.getData().getFetched() == null) {

				log.warn("Market quote API returned no usable data for {} matched stocks.", matchedStocks.size());

				return result;
			}

			for (MarketQuoteDataDto quote : response.getData().getFetched()) {

				if (quote == null) {
					continue;
				}

				String key = buildQuoteKey(quote.getExchange(), quote.getSymbolToken());

				result.put(key, quote);
			}

		} catch (Exception e) {

			log.error("Market quote fetch failed for {} matched stocks.", matchedStocks.size(), e);
		}

		return result;
	}

	private String buildQuoteKey(String exchange, String symbolToken) {

		return String.valueOf(exchange) + ":" + String.valueOf(symbolToken);
	}

}