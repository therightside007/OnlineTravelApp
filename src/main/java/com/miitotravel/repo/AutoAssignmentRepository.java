package com.miitotravel.repo;

import com.miitotravel.domain.AutoAssignment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AutoAssignmentRepository extends MongoRepository<AutoAssignment, String> {
}
