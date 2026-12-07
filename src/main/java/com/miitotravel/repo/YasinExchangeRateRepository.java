package com.miitotravel.repo;

import com.miitotravel.domain.YasinExchangeRate;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface YasinExchangeRateRepository extends MongoRepository<YasinExchangeRate, String> {
}
