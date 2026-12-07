package com.miitotravel.repo;

import com.miitotravel.domain.AgentBaggagePrice;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AgentBaggagePriceRepository extends MongoRepository<AgentBaggagePrice, String> {
}
