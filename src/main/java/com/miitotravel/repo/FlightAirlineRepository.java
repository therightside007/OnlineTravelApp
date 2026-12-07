package com.miitotravel.repo;

import com.miitotravel.domain.FlightAirline;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FlightAirlineRepository extends MongoRepository<FlightAirline, String> {
}
