package com.lovish.tradingscanner.marketdata;

import java.util.List;

public class CandleResponseDto {

	private String tradingSymbol;

	private String exchange;

	private String interval;

	private List<CandleDto> candles;

	public CandleResponseDto() {
	}

	public CandleResponseDto(String tradingSymbol, String exchange, String interval, List<CandleDto> candles) {

		this.tradingSymbol = tradingSymbol;
		this.exchange = exchange;
		this.interval = interval;
		this.candles = candles;
	}

	public String getTradingSymbol() {
		return tradingSymbol;
	}

	public void setTradingSymbol(String tradingSymbol) {
		this.tradingSymbol = tradingSymbol;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public String getInterval() {
		return interval;
	}

	public void setInterval(String interval) {
		this.interval = interval;
	}

	public List<CandleDto> getCandles() {
		return candles;
	}

	public void setCandles(List<CandleDto> candles) {
		this.candles = candles;
	}
}