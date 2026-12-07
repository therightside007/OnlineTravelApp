package com.miitotravel.repo;

import com.miitotravel.domain.OnlinePayment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OnlinePaymentRepository extends MongoRepository<OnlinePayment, String> {
}
