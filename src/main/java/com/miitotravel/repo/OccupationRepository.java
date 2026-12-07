package com.miitotravel.repo;

import com.miitotravel.domain.Occupation;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OccupationRepository extends MongoRepository<Occupation, String> {
}
