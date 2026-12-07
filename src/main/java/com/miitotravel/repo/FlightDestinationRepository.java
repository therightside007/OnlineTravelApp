package com.miitotravel.repo;

import com.miitotravel.domain.FlightDestination;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FlightDestinationRepository extends MongoRepository<FlightDestination, String> {
}
