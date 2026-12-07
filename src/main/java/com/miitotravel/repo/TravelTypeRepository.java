package com.miitotravel.repo;

import com.miitotravel.domain.TravelType;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TravelTypeRepository extends MongoRepository<TravelType, String> {
}
