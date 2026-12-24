package com.lovish.tradingscanner.dto;

import com.lovish.tradingscanner.enums.Timeframe;

public class SupertrendInputDto {

	private String exchange;
	private String tradingSymbol;
	private String symbolToken;
	private Timeframe interval;

	private int period;

	private int atrPeriod;

	private double multiplier;

	public SupertrendInputDto() {
		super();
	}

	public SupertrendInputDto(String exchange, String tradingSymbol, String symbolToken, Timeframe interval, int period,
			int atrPeriod, double multiplier) {
		super();
		this.exchange = exchange;
		this.tradingSymbol = tradingSymbol;
		this.symbolToken = symbolToken;
		this.interval = interval;
		this.period = period;
		this.atrPeriod = atrPeriod;
		this.multiplier = multiplier;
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

	public int getAtrPeriod() {
		return atrPeriod;
	}

	public void setAtrPeriod(int atrPeriod) {
		this.atrPeriod = atrPeriod;
	}

	public double getMultiplier() {
		return multiplier;
	}

	public void setMultiplier(double multiplier) {
		this.multiplier = multiplier;
	}

}
