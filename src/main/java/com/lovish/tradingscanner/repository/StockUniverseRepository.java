package com.lovish.tradingscanner.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.lovish.tradingscanner.entity.StockUniverseEntity;
import com.lovish.tradingscanner.enums.StockUniverse;

public interface StockUniverseRepository extends MongoRepository<StockUniverseEntity, String> {

	Optional<StockUniverseEntity> findByUniverse(StockUniverse universe);

	boolean existsByUniverse(StockUniverse universe);

	List<StockUniverseEntity> findAllByUniverse(StockUniverse universe);

	long countByUniverse(StockUniverse universe);
}