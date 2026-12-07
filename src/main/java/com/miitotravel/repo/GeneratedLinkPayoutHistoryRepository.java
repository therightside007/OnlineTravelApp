package com.miitotravel.repo;

import com.miitotravel.domain.GeneratedLinkPayoutHistory;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GeneratedLinkPayoutHistoryRepository extends MongoRepository<GeneratedLinkPayoutHistory, String> {
}
