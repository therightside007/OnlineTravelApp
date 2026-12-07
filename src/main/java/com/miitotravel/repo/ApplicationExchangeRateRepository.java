package com.miitotravel.repo;

import com.miitotravel.domain.ApplicationExchangeRate;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ApplicationExchangeRateRepository extends MongoRepository<ApplicationExchangeRate, String> {
}
