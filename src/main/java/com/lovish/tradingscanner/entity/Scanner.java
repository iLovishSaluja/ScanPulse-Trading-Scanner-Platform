package com.lovish.tradingscanner.entity;

import java.time.LocalDateTime;
import com.lovish.tradingscanner.enums.StockUniverse;
import com.lovish.tradingscanner.enums.ConditionMatchType;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "scanners")
public class Scanner {

	@Id
	private String id;

	private String scannerName;
	private String description;

	private StockUniverse universe;
	private ConditionMatchType conditionMatchType;

	private String createdBy;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	private List<Condition> conditions;

	public Scanner() {
		super();
	}

	public Scanner(String id, String scannerName, String description, StockUniverse universe,
			ConditionMatchType conditionMatchType, String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt,
			List<Condition> conditions) {
		super();
		this.id = id;
		this.scannerName = scannerName;
		this.description = description;
		this.universe = universe;
		this.conditionMatchType = conditionMatchType;
		this.createdBy = createdBy;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.conditions = conditions;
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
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

	public List<Condition> getConditions() {
		return conditions;
	}

	public void setConditions(List<Condition> conditions) {
		this.conditions = conditions;
	}

}
