package com.miitotravel.repo;

import com.miitotravel.domain.GlobalBaggagePrice;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GlobalBaggagePriceRepository extends MongoRepository<GlobalBaggagePrice, String> {
}
