package com.lovish.tradingscanner.marketdata;

import com.lovish.tradingscanner.enums.*;

public class CandleRequestDto {

	private String exchange;

	private String symbol;

	private Timeframe interval;

	private int period;

	public CandleRequestDto() {
	}

	public CandleRequestDto(String exchange, String symbol, Timeframe interval, int period) {

		this.exchange = exchange;
		this.symbol = symbol;
		this.interval = interval;
		this.period = period;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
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