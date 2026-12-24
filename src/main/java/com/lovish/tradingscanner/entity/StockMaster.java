package com.lovish.tradingscanner.entity;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "stock_master")
public class StockMaster {

	@Id
	private String id;
	@Indexed
	private String exchange;
	@Indexed
	private String tradingSymbol;

	private String symbolToken;
	@Indexed
	private String companyName;

	public StockMaster() {
	}

	public StockMaster(String exchange, String tradingSymbol, String symbolToken, String companyName) {
		this.exchange = exchange;
		this.tradingSymbol = tradingSymbol;
		this.symbolToken = symbolToken;
		this.companyName = companyName;
	}

	public String getId() {
		return id;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public String getTradingSymbol() {
		return tradingSymbol;
	}

	public void setTradingSymbol(String tradingSymbol) {
		this.tradingSymbol = tradingSymbol;
	}

	public String getSymbolToken() {
		return symbolToken;
	}

	public void setSymbolToken(String symbolToken) {
		this.symbolToken = symbolToken;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
}