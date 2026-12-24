package com.lovish.tradingscanner.scanner;

import com.lovish.tradingscanner.enums.*;
import java.util.List;

import com.lovish.tradingscanner.dto.ConditionDto;

public class ScannerEngineRequestDto {

	private String scannerName;

	private StockUniverse universe;

	private List<ConditionDto> conditions;

	private ConditionMatchType conditionMatchType;

	public ScannerEngineRequestDto() {
	}

	public ScannerEngineRequestDto(String scannerName, StockUniverse universe, List<ConditionDto> conditions,
			ConditionMatchType conditionMatchType) {
		super();
		this.scannerName = scannerName;
		this.universe = universe;
		this.conditions = conditions;
		this.conditionMatchType = conditionMatchType;
	}

	public String getScannerName() {
		return scannerName;
	}

	public void setScannerName(String scannerName) {
		this.scannerName = scannerName;
	}

	public StockUniverse getUniverse() {
		return universe;
	}

	public void setUniverse(StockUniverse universe) {
		this.universe = universe;
	}

	public List<ConditionDto> getConditions() {
		return conditions;
	}

	public void setConditions(List<ConditionDto> conditions) {
		this.conditions = conditions;
	}

	public ConditionMatchType getConditionMatchType() {
		return conditionMatchType;
	}

	public void setConditionMatchType(ConditionMatchType conditionMatchType) {
		this.conditionMatchType = conditionMatchType;
	}

}