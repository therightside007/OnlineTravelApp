package com.miitotravel.repo;

import com.miitotravel.domain.AgentPayoutHistory;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AgentPayoutHistoryRepository extends MongoRepository<AgentPayoutHistory, String> {
}
