package com.lovish.tradingscanner.service;

import com.lovish.tradingscanner.entity.Scanner;
import com.lovish.tradingscanner.scanner.ScannerEngineResponseDto;

public interface ScannerEngineService {

	ScannerEngineResponseDto runScanner(Scanner scanner);
}