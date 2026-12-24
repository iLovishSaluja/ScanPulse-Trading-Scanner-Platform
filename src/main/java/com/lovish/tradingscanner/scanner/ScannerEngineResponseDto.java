package com.lovish.tradingscanner.scanner;

import java.util.List;

import com.lovish.tradingscanner.enums.StockUniverse;

public class ScannerEngineResponseDto {

	private String scannerName;

	private StockUniverse universe;

	private int totalStocksScanned;

	private int matchedStocks;

	private List<ScannerMatchDto> matches;

	private long executionTimeMs;

	public ScannerEngineResponseDto() {
	}

	public ScannerEngineResponseDto(String scannerName, StockUniverse universe, int totalStocksScanned,
			int matchedStocks, List<ScannerMatchDto> matches, long executionTimeMs) {
		super();
		this.scannerName = scannerName;
		this.universe = universe;
		this.totalStocksScanned = totalStocksScanned;
		this.matchedStocks = matchedStocks;
		this.matches = matches;
		this.executionTimeMs = executionTimeMs;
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

	public int getTotalStocksScanned() {
		return totalStocksScanned;
	}

	public void setTotalStocksScanned(int totalStocksScanned) {
		this.totalStocksScanned = totalStocksScanned;
	}

	public int getMatchedStocks() {
		return matchedStocks;
	}

	public void setMatchedStocks(int matchedStocks) {
		this.matchedStocks = matchedStocks;
	}

	public List<ScannerMatchDto> getMatches() {
		return matches;
	}

	public void setMatches(List<ScannerMatchDto> matches) {
		this.matches = matches;
	}

	public long getExecutionTimeMs() {
		return executionTimeMs;
	}

	public void setExecutionTimeMs(long executionTimeMs) {
		this.executionTimeMs = executionTimeMs;
	}

}