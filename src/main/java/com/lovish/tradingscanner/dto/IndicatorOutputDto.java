package com.lovish.tradingscanner.dto;

public class IndicatorOutputDto {

	private Double value;

	public IndicatorOutputDto() {
		super();
	}

	public IndicatorOutputDto(Double value) {
		super();
		this.value = value;
	}

	public Double getValue() {
		return value;
	}

	public void setValue(Double value) {
		this.value = value;
	}

}
