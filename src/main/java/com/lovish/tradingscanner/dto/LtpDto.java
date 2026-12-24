package com.lovish.tradingscanner.dto;

public class LtpDto {

	private String symbol;

	private Double ltp;

	public LtpDto() {
		super();
	}

	public LtpDto(String symbol, Double ltp) {
		super();
		this.symbol = symbol;
		this.ltp = ltp;
	}

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public Double getLtp() {
		return ltp;
	}

	public void setLtp(Double ltp) {
		this.ltp = ltp;
	}

}
