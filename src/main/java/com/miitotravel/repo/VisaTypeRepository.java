package com.miitotravel.repo;

import com.miitotravel.domain.VisaType;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface VisaTypeRepository extends MongoRepository<VisaType, String> {
}
