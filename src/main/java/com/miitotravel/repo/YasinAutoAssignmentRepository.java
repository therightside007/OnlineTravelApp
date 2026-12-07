package com.miitotravel.repo;

import com.miitotravel.domain.YasinAutoAssignment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface YasinAutoAssignmentRepository extends MongoRepository<YasinAutoAssignment, String> {
}
