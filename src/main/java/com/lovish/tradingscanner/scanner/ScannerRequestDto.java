package com.lovish.tradingscanner.scanner;

import com.lovish.tradingscanner.dto.*;
import java.util.List;

import com.lovish.tradingscanner.enums.StockUniverse;

public class ScannerRequestDto {

	private StockUniverse universe;

	private List<ConditionDto> conditions;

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
}
