package com.miitotravel.repo;

import com.miitotravel.domain.VisaDuration;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface VisaDurationRepository extends MongoRepository<VisaDuration, String> {
}
