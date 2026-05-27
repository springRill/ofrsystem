package com.ofrsystem.offer.repository;

import com.ofrsystem.offer.document.OfferDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface OfferRepository extends MongoRepository<OfferDocument, String> {

    Optional<OfferDocument> findByCandidateId(Long id);

}
