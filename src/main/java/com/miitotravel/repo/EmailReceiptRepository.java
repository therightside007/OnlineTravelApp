package com.miitotravel.repo;

import com.miitotravel.domain.EmailReceipt;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmailReceiptRepository extends MongoRepository<EmailReceipt, String> {
}
