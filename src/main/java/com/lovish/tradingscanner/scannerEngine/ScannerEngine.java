package com.lovish.tradingscanner.scannerEngine;

import com.lovish.tradingscanner.scanner.*;

public interface ScannerEngine {

	public ScannerResultDto executeScanner(ScannerRequestDto request);

	public ScannerEngineResponseDto scan(ScannerEngineRequestDto request);
}
