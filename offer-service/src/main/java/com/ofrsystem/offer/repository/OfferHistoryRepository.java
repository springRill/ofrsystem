package com.ofrsystem.offer.repository;

import com.ofrsystem.offer.document.OfferHistoryDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OfferHistoryRepository extends MongoRepository<OfferHistoryDocument, String> {

    List<OfferHistoryDocument> findBySnapshotCandidateId(Long candidateId);
}
