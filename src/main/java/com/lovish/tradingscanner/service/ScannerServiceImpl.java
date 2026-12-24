package com.lovish.tradingscanner.service;

import com.lovish.tradingscanner.dto.ScannerResultDto;
import com.lovish.tradingscanner.scanner.ScannerEngineResponseDto;
import com.lovish.tradingscanner.scannerEngine.ScannerEngine;
import java.util.List;
import java.time.LocalDateTime;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.mapper.*;
import com.lovish.tradingscanner.dto.CreateScannerRequestDto;
import com.lovish.tradingscanner.dto.ScannerResponseDto;
import com.lovish.tradingscanner.entity.Scanner;
import com.lovish.tradingscanner.exception.ScannerNotFoundException;
import com.lovish.tradingscanner.mapper.ScannerMapper;
import com.lovish.tradingscanner.repository.ScannerRepository;
import java.util.*;
import com.lovish.tradingscanner.scanner.ScannerEngineRequestDto;

@Service
public class ScannerServiceImpl implements ScannerService {

	private final ScannerRepository scannerRepo;
	private final ScannerEngineService scannerEngineService;

	public ScannerServiceImpl(ScannerRepository scannerRepo, ScannerEngineService scannerEngineService) {

		this.scannerRepo = scannerRepo;
		this.scannerEngineService = scannerEngineService;
	}

	@Override
	public ScannerResponseDto createScanner(CreateScannerRequestDto dto) {
		Scanner scan = ScannerMapper.toEntity(dto);
		scan.setCreatedBy(getCurrentUsername());
		scan.setCreatedAt(LocalDateTime.now());
		scan.setUpdatedAt(LocalDateTime.now());
		Scanner savedScan = scannerRepo.save(scan);

		ScannerResponseDto response = ScannerMapper.toResponse(savedScan);

		return response;

	}

	@Override
	public ScannerResponseDto getScannerById(String id) {

		Scanner scanner = scannerRepo.findByIdAndCreatedBy(id, getCurrentUsername())
				.orElseThrow(() -> new ScannerNotFoundException(id));

		return ScannerMapper.toResponse(scanner);
	}

	@Override
	public List<ScannerResponseDto> getMyScanners() {
		List<Scanner> list = scannerRepo.findByCreatedBy(getCurrentUsername());
		return list.stream().map(ScannerMapper::toResponse).toList();
	}

	@Override
	public ScannerResponseDto updateScanner(UpdateScannerRequestDto dto, String id) {

		Scanner scanner = scannerRepo.findByIdAndCreatedBy(id, getCurrentUsername())
				.orElseThrow(() -> new ScannerNotFoundException("Scanner not found with id: " + id));
		scanner.setScannerName(dto.getScannerName());
		scanner.setUniverse(dto.getUniverse());
		scanner.setConditionMatchType(dto.getConditionMatchType());
		scanner.setUpdatedAt(LocalDateTime.now());
		scanner.setConditions(dto.getConditions().stream().map(ConditionMapper::toEntity).toList());

		Scanner updatedScanner = scannerRepo.save(scanner);

		return ScannerMapper.toResponse(updatedScanner);
	}

	@Override
	public ScannerResponseDto deleteScanner(String id) {
		Scanner scanner = scannerRepo.findByIdAndCreatedBy(id, getCurrentUsername())
				.orElseThrow(() -> new ScannerNotFoundException(id));

		scannerRepo.delete(scanner);

		return ScannerMapper.toResponse(scanner);
	}

	private String getCurrentUsername() {
		return SecurityContextHolder.getContext().getAuthentication().getName();
	}

	@Override
	public List<ScannerResultDto> runScanner(String scannerId) {

		Scanner scanner = scannerRepo.findByIdAndCreatedBy(scannerId, getCurrentUsername())
				.orElseThrow(() -> new ScannerNotFoundException(scannerId));
		ScannerEngineResponseDto response = scannerEngineService.runScanner(scanner);

		List<ScannerResultDto> results = new ArrayList<>();

		response.getMatches().forEach(match -> {

			ScannerResultDto result = new ScannerResultDto();

			result.setSymbol(match.getTradingSymbol());
			result.setStockName(match.getCompanyName());
			result.setCurrentPrice(match.getLastPrice());
			result.setVolume(match.getVolume());
			result.setPercentChange(match.getChangePercent());

			results.add(result);
		});

		return results;
	}

}
