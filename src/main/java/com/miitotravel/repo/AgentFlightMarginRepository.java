package com.miitotravel.repo;

import com.miitotravel.domain.AgentFlightMargin;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AgentFlightMarginRepository extends MongoRepository<AgentFlightMargin, String> {
}
