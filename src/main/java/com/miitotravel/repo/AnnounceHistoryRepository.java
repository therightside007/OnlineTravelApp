package com.miitotravel.repo;

import com.miitotravel.domain.AnnounceHistory;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AnnounceHistoryRepository extends MongoRepository<AnnounceHistory, String> {
}
