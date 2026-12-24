package com.lovish.tradingscanner.mapper;

import com.lovish.tradingscanner.entity.Scanner;

import java.util.*;
import com.lovish.tradingscanner.dto.*;

public class ScannerMapper {
	private ScannerMapper() {
	}

	public static Scanner toEntity(CreateScannerRequestDto dto) {

		Scanner scanner = new Scanner();

		scanner.setScannerName(dto.getScannerName());

		scanner.setUniverse(dto.getUniverse());

		scanner.setConditionMatchType(dto.getConditionMatchType());

		scanner.setConditions(dto.getConditions().stream().map(ConditionMapper::toEntity).toList());

		return scanner;
	}

	public static ScannerResponseDto toResponse(Scanner scanner) {

		ScannerResponseDto response = new ScannerResponseDto();

		response.setScannerName(scanner.getScannerName());

		response.setUniverse(scanner.getUniverse());
		response.setConditionMatchType(scanner.getConditionMatchType());

		List<ConditionDto> list = new ArrayList<>();

		for (int i = 0; i < scanner.getConditions().size(); i++) {
			list.add(ConditionMapper.toDto(scanner.getConditions().get(i)));
		}

		response.setConditions(list);

		response.setId(scanner.getId());
		response.setCreatedAt(scanner.getCreatedAt());
		response.setUpdatedAt(scanner.getUpdatedAt());

		return response;
	}
}
