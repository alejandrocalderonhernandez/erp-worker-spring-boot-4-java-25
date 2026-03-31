package com.debuggeandoideas.worker.batch.mongo.repositories;

import com.debuggeandoideas.worker.batch.mongo.documents.CatalogDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CatalogRepository extends MongoRepository<CatalogDocument, String> {
}
