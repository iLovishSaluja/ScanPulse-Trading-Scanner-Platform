package com.lovish.tradingscanner.service;

import java.io.ByteArrayInputStream;
import java.util.List;

import com.lovish.tradingscanner.dto.ScannerResultDto;

public interface ExcelExportService {

	ByteArrayInputStream exportScannerResults(List<ScannerResultDto> results);

}