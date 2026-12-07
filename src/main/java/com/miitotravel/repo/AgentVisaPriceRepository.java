package com.miitotravel.repo;

import com.miitotravel.domain.AgentVisaPrice;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AgentVisaPriceRepository extends MongoRepository<AgentVisaPrice, String> {
}
