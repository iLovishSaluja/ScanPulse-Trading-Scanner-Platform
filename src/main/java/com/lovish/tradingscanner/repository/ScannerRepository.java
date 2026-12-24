package com.lovish.tradingscanner.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.lovish.tradingscanner.entity.*;

@Repository
public interface ScannerRepository  extends MongoRepository<Scanner, String>{

    List<Scanner> findByCreatedBy(String createdBy);

    Optional<Scanner> findByIdAndCreatedBy(
            String id,
            String createdBy);
}
