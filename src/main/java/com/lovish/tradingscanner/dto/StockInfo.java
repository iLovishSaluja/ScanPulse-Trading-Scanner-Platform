package com.lovish.tradingscanner.dto;

public class StockInfo {

	private String exchange;
	private String tradingSymbol;
	private String symbolToken;
	private String companyName;

	public StockInfo() {
	}

	public StockInfo(String exchange, String tradingSymbol, String symbolToken, String companyName) {
		super();
		this.exchange = exchange;
		this.tradingSymbol = tradingSymbol;
		this.symbolToken = symbolToken;
		this.companyName = companyName;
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
