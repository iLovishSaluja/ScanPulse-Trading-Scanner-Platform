package com.lovish.tradingscanner.scanner;

public class ScannerMatchDto {

	private String tradingSymbol;

	private String companyName;

	private Double lastPrice;

	private Double changePercent;

	private Long volume;

	public ScannerMatchDto() {
	}

	public ScannerMatchDto(String tradingSymbol, String companyName, Double lastPrice, Double changePercent,
			Long volume) {

		this.tradingSymbol = tradingSymbol;
		this.companyName = companyName;
		this.lastPrice = lastPrice;
		this.changePercent = changePercent;
		this.volume = volume;
	}

	public String getTradingSymbol() {
		return tradingSymbol;
	}

	public void setTradingSymbol(String tradingSymbol) {
		this.tradingSymbol = tradingSymbol;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public Double getLastPrice() {
		return lastPrice;
	}

	public void setLastPrice(Double lastPrice) {
		this.lastPrice = lastPrice;
	}

	public Double getChangePercent() {
		return changePercent;
	}

	public void setChangePercent(Double changePercent) {
		this.changePercent = changePercent;
	}

	public Long getVolume() {
		return volume;
	}

	public void setVolume(Long volume) {
		this.volume = volume;
	}
}