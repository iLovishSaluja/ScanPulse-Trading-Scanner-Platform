package com.lovish.tradingscanner.dto;

public class AngelCandleRequestDto {

	private String exchange;

	private String symboltoken;

	private String interval;

	private String fromdate;

	private String todate;

	public AngelCandleRequestDto() {
	}

	public AngelCandleRequestDto(String exchange, String symboltoken, String interval, String fromdate, String todate) {

		this.exchange = exchange;
		this.symboltoken = symboltoken;
		this.interval = interval;
		this.fromdate = fromdate;
		this.todate = todate;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public String getSymboltoken() {
		return symboltoken;
	}

	public void setSymboltoken(String symboltoken) {
		this.symboltoken = symboltoken;
	}

	public String getInterval() {
		return interval;
	}

	public void setInterval(String interval) {
		this.interval = interval;
	}

	public String getFromdate() {
		return fromdate;
	}

	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	public String getTodate() {
		return todate;
	}

	public void setTodate(String todate) {
		this.todate = todate;
	}
}