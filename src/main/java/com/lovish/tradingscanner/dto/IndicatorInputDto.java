package com.lovish.tradingscanner.dto;

import com.lovish.tradingscanner.enums.*;

public class IndicatorInputDto {
	private String exchange;

	private String tradingSymbol;

	private String symbolToken;

	private Timeframe interval;

	private int period;

	public IndicatorInputDto() {
		super();
	}

	public IndicatorInputDto(String exchange, String tradingSymbol, String symbolToken, Timeframe interval,
			int period) {
		super();
		this.exchange = exchange;
		this.tradingSymbol = tradingSymbol;
		this.symbolToken = symbolToken;
		this.interval = interval;
		this.period = period;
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

	public Timeframe getInterval() {
		return interval;
	}

	public void setInterval(Timeframe interval) {
		this.interval = interval;
	}

	public int getPeriod() {
		return period;
	}

	public void setPeriod(int period) {
		this.period = period;
	}

}
