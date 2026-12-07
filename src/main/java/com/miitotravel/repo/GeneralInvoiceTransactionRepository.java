package com.miitotravel.repo;

import com.miitotravel.domain.GeneralInvoiceTransaction;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GeneralInvoiceTransactionRepository extends MongoRepository<GeneralInvoiceTransaction, String> {
}
