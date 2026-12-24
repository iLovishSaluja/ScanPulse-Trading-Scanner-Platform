package com.lovish.tradingscanner.client;

import java.io.IOException;

import org.springframework.stereotype.Component;

import yahoofinance.Stock;
import yahoofinance.YahooFinance;

@Component
public class YahooFinanceClient {

	public Stock getStock(String symbol) throws IOException {

		Stock stock = YahooFinance.get(symbol);

		if (stock == null) {
			throw new RuntimeException("Stock not found: " + symbol);
		}

		return stock;
	}
}