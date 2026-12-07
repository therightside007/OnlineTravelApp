package com.miitotravel.repo;

import com.miitotravel.domain.SmsReceipt;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SmsReceiptRepository extends MongoRepository<SmsReceipt, String> {
}
