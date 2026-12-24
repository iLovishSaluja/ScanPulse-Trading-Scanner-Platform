package com.lovish.tradingscanner.broker;

import com.lovish.tradingscanner.client.*;
import com.lovish.tradingscanner.dto.*;

import java.util.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AngelBrokerClient implements BrokerClient {

	private static final Logger log = LoggerFactory.getLogger(AngelBrokerClient.class);

	private final AngelApiClient angelApiClient;

	public AngelBrokerClient(AngelApiClient angelApiClient) {

		this.angelApiClient = angelApiClient;

	}

	@Override
	public List<StockDataDto> fetchMarketData() {

		return Collections.emptyList();

	}

	@Override
	public List<ScriptSearchDto> searchScrip(String keyword) {

		return angelApiClient.searchScrip(keyword);

	}

	@Override
	public ScriptSearchDto getEquityScript(String symbol) {

		List<ScriptSearchDto> scripts = searchScrip(symbol);

		// Nothing returned from Angel
		if (scripts == null || scripts.isEmpty()) {

			log.warn("No script found for symbol: {}", symbol);

			return null;
		}

		// First preference -> NSE EQ
		for (ScriptSearchDto s : scripts) {

			if (s.getSymbol() != null && s.getSymbol().equalsIgnoreCase(symbol + "-EQ")) {

				return s;
			}
		}

		// Second preference -> exact trading symbol (some stocks don't have -EQ)
		for (ScriptSearchDto s : scripts) {

			if (s.getSymbol() != null && s.getSymbol().equalsIgnoreCase(symbol)) {

				return s;
			}
		}

		// If nothing matched
		log.warn("EQ symbol not found for: {}", symbol);
		log.debug("Available symbols returned by Angel for {}: {}", symbol,
				scripts.stream().map(ScriptSearchDto::getSymbol).filter(Objects::nonNull).toList());

		return null;
	}

	@Override
	public LtpResponseDto getLtp(String exchange, String tradingSymbol, String symbolToken) {

		return angelApiClient.getLtp(exchange, tradingSymbol, symbolToken);

	}

	@Override
	public boolean refreshSession() {

		return angelApiClient.refreshSession();

	}

	@Override
	public MarketQuoteResponseDto getMarketQuote(MarketQuoteRequestDto request) {

		return angelApiClient.getMarketQuote(request);

	}

	@Override
	public AngelCandleResponseDto getHistoricalCandles(AngelCandleRequestDto request) {

		return angelApiClient.getHistoricalCandles(request);

	}

	public List<AngelInstrumentDto> downloadScripMaster() {

		return angelApiClient.downloadScripMaster();
	}

}