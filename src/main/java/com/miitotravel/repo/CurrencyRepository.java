package com.miitotravel.repo;

import com.miitotravel.domain.Currency;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CurrencyRepository extends MongoRepository<Currency, String> {
}
