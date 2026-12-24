package com.lovish.tradingscanner.dto;

public class DateRangeDto {

	private String fromDate;
	private String toDate;

	public DateRangeDto() {
		super();
	}

	public DateRangeDto(String fromDate, String toDate) {
		super();
		this.fromDate = fromDate;
		this.toDate = toDate;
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
