package com.miitotravel.repo;

import com.miitotravel.domain.TermsCondition;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TermsConditionRepository extends MongoRepository<TermsCondition, String> {
}
