package com.lovish.tradingscanner.controller;

import java.io.ByteArrayInputStream;
import java.util.List;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lovish.tradingscanner.dto.CreateScannerRequestDto;
import com.lovish.tradingscanner.dto.ScannerResponseDto;
import com.lovish.tradingscanner.dto.ScannerResultDto;
import com.lovish.tradingscanner.dto.UpdateScannerRequestDto;
import com.lovish.tradingscanner.service.ExcelExportService;
import com.lovish.tradingscanner.service.ScannerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/scanner")
public class ScannerController {

    private final ScannerService scannerService;
    private final ExcelExportService excelExportService;

    public ScannerController(
            ScannerService scannerService,
            ExcelExportService excelExportService) {

        this.scannerService = scannerService;
        this.excelExportService = excelExportService;
    }

    @PostMapping("/createScanner")
    public ResponseEntity<ScannerResponseDto> createScanner(
            @Valid @RequestBody CreateScannerRequestDto dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(scannerService.createScanner(dto));
    }

    @GetMapping("/getScannerById/{id}")
    public ResponseEntity<ScannerResponseDto> getScannerById(
            @PathVariable("id") String id) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(scannerService.getScannerById(id));
    }

    @GetMapping("/getMyScanners")
    public ResponseEntity<List<ScannerResponseDto>> getMyScanners() {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(scannerService.getMyScanners());
    }

    @PutMapping("/updateScanner/{id}")
    public ResponseEntity<ScannerResponseDto> updateScanner(
            @Valid @RequestBody UpdateScannerRequestDto dto,
            @PathVariable("id") String id) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(scannerService.updateScanner(dto, id));
    }

    @DeleteMapping("/deleteScanner/{id}")
    public ResponseEntity<ScannerResponseDto> deleteScanner(
            @PathVariable("id") String id) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(scannerService.deleteScanner(id));
    }

    @GetMapping("/runScanner/{scannerId}")
    public ResponseEntity<List<ScannerResultDto>> runScanner(
            @PathVariable String scannerId) {

        return ResponseEntity.ok(
                scannerService.runScanner(scannerId));
    }

    @GetMapping("/export/excel/{scannerId}")
    public ResponseEntity<InputStreamResource> exportScannerResultsToExcel(
            @PathVariable String scannerId) {

        List<ScannerResultDto> results =
                scannerService.runScanner(scannerId);

        ByteArrayInputStream excelFile =
                excelExportService.exportScannerResults(results);

        HttpHeaders headers = new HttpHeaders();

        headers.add(
                HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=scanner-results.xlsx");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(
                        MediaType.parseMediaType(
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(excelFile));
    }
    
}
