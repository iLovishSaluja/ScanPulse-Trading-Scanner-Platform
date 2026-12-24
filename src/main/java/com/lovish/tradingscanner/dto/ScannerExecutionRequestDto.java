package com.lovish.tradingscanner.dto;

import com.lovish.tradingscanner.enums.StockUniverse;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ScannerExecutionRequestDto {

	@NotBlank(message = "Scanner ID is required")
	private String scannerId;

	@NotNull(message = "Universe is required")
	private StockUniverse universe;

	public ScannerExecutionRequestDto() {
	}

	public ScannerExecutionRequestDto(String scannerId, StockUniverse universe) {
		this.scannerId = scannerId;
		this.universe = universe;
	}

	public String getScannerId() {
		return scannerId;
	}

	public void setScannerId(String scannerId) {
		this.scannerId = scannerId;
	}

	public StockUniverse getUniverse() {
		return universe;
	}

	public void setUniverse(StockUniverse universe) {
		this.universe = universe;
	}
}