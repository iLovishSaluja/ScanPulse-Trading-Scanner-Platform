package com.lovish.tradingscanner.dto;

import com.lovish.tradingscanner.enums.StockUniverse;
import com.lovish.tradingscanner.enums.ConditionMatchType;
import java.time.LocalDateTime;
import java.util.*;

public class ScannerResponseDto {

	private String id;

	private String scannerName;

	private List<ConditionDto> conditions;

	private LocalDateTime createdAt;

	private StockUniverse universe;

	private ConditionMatchType conditionMatchType;

	private LocalDateTime updatedAt;

	public ScannerResponseDto() {
		super();
	}

	public ScannerResponseDto(String id, String scannerName, List<ConditionDto> conditions, LocalDateTime createdAt,
			StockUniverse universe, ConditionMatchType conditionMatchType, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.scannerName = scannerName;
		this.conditions = conditions;
		this.createdAt = createdAt;
		this.universe = universe;
		this.conditionMatchType = conditionMatchType;
		this.updatedAt = updatedAt;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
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
