package com.lovish.tradingscanner.scannerEngine;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lovish.tradingscanner.dto.StockInfo;
import com.lovish.tradingscanner.entity.StockUniverseEntity;
import com.lovish.tradingscanner.enums.StockUniverse;
import com.lovish.tradingscanner.exception.InvalidConditionException;
import com.lovish.tradingscanner.repository.StockUniverseRepository;

@Service
public class UniverseLoaderImpl implements UniverseLoader {

	private final StockUniverseRepository repository;

	public UniverseLoaderImpl(StockUniverseRepository repository) {
		this.repository = repository;
	}

	@Override
	public List<StockInfo> loadStocks(StockUniverse universe) {

		StockUniverseEntity entity = repository.findByUniverse(universe)
				.orElseThrow(() -> new InvalidConditionException("Universe not found : " + universe));

		return entity.getStocks();
	}
}