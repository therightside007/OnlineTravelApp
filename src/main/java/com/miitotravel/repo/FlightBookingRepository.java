package com.miitotravel.repo;

import com.miitotravel.domain.FlightBooking;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FlightBookingRepository extends MongoRepository<FlightBooking, String> {
}
