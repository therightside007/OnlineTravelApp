package com.miitotravel.repo;

import com.miitotravel.domain.Payout;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PayoutRepository extends MongoRepository<Payout, String> {
}
