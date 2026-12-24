package com.lovish.tradingscanner.repository;
import com.lovish.tradingscanner.entity.Stock;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StockRepository extends MongoRepository<Stock, String> {

}
