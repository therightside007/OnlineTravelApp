package com.miitotravel.repo;

import com.miitotravel.domain.AdminOnlinePayment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AdminOnlinePaymentRepository extends MongoRepository<AdminOnlinePayment, String> {
}
