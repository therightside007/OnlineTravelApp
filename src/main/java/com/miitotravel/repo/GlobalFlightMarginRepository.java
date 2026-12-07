package com.miitotravel.repo;

import com.miitotravel.domain.GlobalFlightMargin;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GlobalFlightMarginRepository extends MongoRepository<GlobalFlightMargin, String> {
}
