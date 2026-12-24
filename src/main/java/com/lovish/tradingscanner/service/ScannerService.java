package com.lovish.tradingscanner.service;

import com.lovish.tradingscanner.dto.*;
import java.util.*;

public interface ScannerService {

	ScannerResponseDto createScanner(CreateScannerRequestDto dto);

	ScannerResponseDto getScannerById(String id);

	List<ScannerResponseDto> getMyScanners();

	ScannerResponseDto updateScanner(UpdateScannerRequestDto dto, String id);

	ScannerResponseDto deleteScanner(String id);

	List<ScannerResultDto> runScanner(String scannerId);

}
