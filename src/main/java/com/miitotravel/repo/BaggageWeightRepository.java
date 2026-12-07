package com.miitotravel.repo;

import com.miitotravel.domain.BaggageWeight;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BaggageWeightRepository extends MongoRepository<BaggageWeight, String> {
}
