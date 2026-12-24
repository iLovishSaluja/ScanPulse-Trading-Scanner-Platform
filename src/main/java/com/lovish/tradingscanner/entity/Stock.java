package com.lovish.tradingscanner.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "stocks")
public class Stock {

	@Id
	private String stockSymbol;
	private String stockName;
	private String exchange;

	public Stock() {
	}

	public Stock(String stockSymbol, String stockName, String exchange) {
		super();
		this.stockSymbol = stockSymbol;
		this.stockName = stockName;
		this.exchange = exchange;
	}

	public String getStockSymbol() {
		return stockSymbol;
	}

	public void setStockSymbol(String stockSymbol) {
		this.stockSymbol = stockSymbol;
	}

	public String getStockName() {
		return stockName;
	}

	public void setStockName(String stockName) {
		this.stockName = stockName;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

}
