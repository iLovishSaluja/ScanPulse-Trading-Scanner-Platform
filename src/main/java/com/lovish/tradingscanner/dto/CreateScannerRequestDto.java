package com.lovish.tradingscanner.dto;

import java.util.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import com.lovish.tradingscanner.enums.StockUniverse;
import com.lovish.tradingscanner.enums.ConditionMatchType;

public class CreateScannerRequestDto {

	@NotBlank(message = "scanner name is required")
	private String scannerName;

	@NotEmpty(message = "enter atleast one condition")
	@Valid
	private List<ConditionDto> conditions;
	private StockUniverse universe;

	private ConditionMatchType conditionMatchType;

	public CreateScannerRequestDto(@NotBlank(message = "scanner name is required") String scannerName,
			@NotEmpty(message = "enter atleast one condition") @Valid List<ConditionDto> conditions,
			StockUniverse universe, ConditionMatchType conditionMatchType) {
		super();
		this.scannerName = scannerName;
		this.conditions = conditions;
		this.universe = universe;
		this.conditionMatchType = conditionMatchType;
	}

	public CreateScannerRequestDto() {
		super();
	}

	public String getScannerName() {
		return scannerName;
	}

	public void setScannerName(String scannerName) {
		this.scannerName = scannerName;
	}

	public List<ConditionDto> getConditions() {
		return conditions;
	}

	public void setConditions(List<ConditionDto> conditions) {
		this.conditions = conditions;
	}

	public StockUniverse getUniverse() {
		return universe;
	}

	public void setUniverse(StockUniverse universe) {
		this.universe = universe;
	}

	public ConditionMatchType getConditionMatchType() {
		return conditionMatchType;
	}

	public void setConditionMatchType(ConditionMatchType conditionMatchType) {
		this.conditionMatchType = conditionMatchType;
	}

}
