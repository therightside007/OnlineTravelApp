package com.miitotravel.repo;

import com.miitotravel.domain.CreditInvoice;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CreditInvoiceRepository extends MongoRepository<CreditInvoice, String> {
}
