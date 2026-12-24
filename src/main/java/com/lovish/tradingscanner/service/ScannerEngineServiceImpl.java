package com.lovish.tradingscanner.service;

import org.springframework.stereotype.Service;

import com.lovish.tradingscanner.entity.Scanner;
import com.lovish.tradingscanner.mapper.ConditionMapper;
import com.lovish.tradingscanner.scanner.ScannerEngineRequestDto;
import com.lovish.tradingscanner.scanner.ScannerEngineResponseDto;
import com.lovish.tradingscanner.scannerEngine.ScannerEngine;

@Service
public class ScannerEngineServiceImpl implements ScannerEngineService {

	private final ScannerEngine scannerEngine;

	public ScannerEngineServiceImpl(ScannerEngine scannerEngine) {
		this.scannerEngine = scannerEngine;
	}

	@Override
	public ScannerEngineResponseDto runScanner(Scanner scanner) {

		ScannerEngineRequestDto request = new ScannerEngineRequestDto();

		request.setScannerName(scanner.getScannerName());
		request.setUniverse(scanner.getUniverse());
		request.setConditionMatchType(scanner.getConditionMatchType());

		request.setConditions(scanner.getConditions().stream().map(ConditionMapper::toDto).toList());

		return scannerEngine.scan(request);
	}
}