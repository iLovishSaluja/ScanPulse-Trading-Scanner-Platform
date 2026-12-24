package com.lovish.tradingscanner.broker;

public class HistoricalCandleResquestDto {

	private String exchange;
	private String symbolToken;
	private String interval;
	private String fromDate;
	private String toDate;

	public HistoricalCandleResquestDto() {
		super();
	}

	public HistoricalCandleResquestDto(String exchange, String symbolToken, String interval, String fromDate,
			String toDate) {
		super();
		this.exchange = exchange;
		this.symbolToken = symbolToken;
		this.interval = interval;
		this.fromDate = fromDate;
		this.toDate = toDate;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public String getSymbolToken() {
		return symbolToken;
	}

	public void setSymbolToken(String symbolToken) {
		this.symbolToken = symbolToken;
	}

	public String getInterval() {
		return interval;
	}

	public void setInterval(String interval) {
		this.interval = interval;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

}
