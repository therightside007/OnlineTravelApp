package com.miitotravel.repo;

import com.miitotravel.domain.GeneralInvoiceBank;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GeneralInvoiceBankRepository extends MongoRepository<GeneralInvoiceBank, String> {
}
