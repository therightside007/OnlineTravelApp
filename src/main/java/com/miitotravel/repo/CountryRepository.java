package com.miitotravel.repo;

import com.miitotravel.domain.Country;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CountryRepository extends MongoRepository<Country, String> {
}
