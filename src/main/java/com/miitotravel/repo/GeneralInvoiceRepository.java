package com.miitotravel.repo;

import com.miitotravel.domain.GeneralInvoice;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GeneralInvoiceRepository extends MongoRepository<GeneralInvoice, String> {
}
