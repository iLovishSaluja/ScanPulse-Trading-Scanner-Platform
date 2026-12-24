package com.lovish.tradingscanner.dto;

import java.time.LocalDateTime;

public class StockDataDto {

	private String symbol;
	private String stockName;
	private String exchange;

	private Double open;
	private Double high;
	private Double low;
	private Double close;

	private Double ltp;

	private Long volume;

	private Double change;
	private Double changePercent;

	private LocalDateTime timeStamp;

	public StockDataDto() {
		super();
	}

	public StockDataDto(String symbol, String stockName, String exchange, Double open, Double high, Double low,
			Double close, Double ltp, Long volume, Double change, Double changePercent, LocalDateTime timeStamp) {
		super();
		this.symbol = symbol;
		this.stockName = stockName;
		this.exchange = exchange;
		this.open = open;
		this.high = high;
		this.low = low;
		this.close = close;
		this.ltp = ltp;
		this.volume = volume;
		this.change = change;
		this.changePercent = changePercent;
		this.timeStamp = timeStamp;
	}

	public String getSymbol() {
		return symbol;
	}

	public String getStockName() {
		return stockName;
	}

	public void setStockName(String stockName) {
		this.stockName = stockName;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public Double getOpen() {
		return open;
	}

	public void setOpen(Double open) {
		this.open = open;
	}

	public Double getHigh() {
		return high;
	}

	public void setHigh(Double high) {
		this.high = high;
	}

	public Double getLow() {
		return low;
	}

	public void setLow(Double low) {
		this.low = low;
	}

	public Double getClose() {
		return close;
	}

	public void setClose(Double close) {
		this.close = close;
	}

	public Double getLtp() {
		return ltp;
	}

	public void setLtp(Double ltp) {
		this.ltp = ltp;
	}

	public Long getVolume() {
		return volume;
	}

	public void setVolume(Long volume) {
		this.volume = volume;
	}

	public Double getChange() {
		return change;
	}

	public void setChange(Double change) {
		this.change = change;
	}

	public Double getChangePercent() {
		return changePercent;
	}

	public void setChangePercent(Double changePercent) {
		this.changePercent = changePercent;
	}

	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}

	public void setTimeStamp(LocalDateTime timeStamp) {
		this.timeStamp = timeStamp;
	}

}
