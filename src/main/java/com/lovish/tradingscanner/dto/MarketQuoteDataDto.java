package com.lovish.tradingscanner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MarketQuoteDataDto {

	private String exchange;

	@JsonProperty("tradingSymbol")
	private String tradingSymbol;

	@JsonProperty("symbolToken")
	private String symbolToken;

	private double ltp;

	@JsonProperty("percentChange")
	private double percentChange;

	@JsonProperty("tradeVolume")
	private long tradeVolume;

	public MarketQuoteDataDto() {
	}

	public MarketQuoteDataDto(String exchange, String tradingSymbol, String symbolToken, double ltp,
			double percentChange, long tradeVolume) {
		super();
		this.exchange = exchange;
		this.tradingSymbol = tradingSymbol;
		this.symbolToken = symbolToken;
		this.ltp = ltp;
		this.percentChange = percentChange;
		this.tradeVolume = tradeVolume;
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

	public double getLtp() {
		return ltp;
	}

	public void setLtp(double ltp) {
		this.ltp = ltp;
	}

	public double getPercentChange() {
		return percentChange;
	}

	public void setPercentChange(double percentChange) {
		this.percentChange = percentChange;
	}

	public long getTradeVolume() {
		return tradeVolume;
	}

	public void setTradeVolume(long tradeVolume) {
		this.tradeVolume = tradeVolume;
	}
}