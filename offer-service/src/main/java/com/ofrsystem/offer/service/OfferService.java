package com.ofrsystem.offer.service;

import com.ofrsystem.event.CalculationEvent;
import com.ofrsystem.offer.document.OfferDocument;
import com.ofrsystem.offer.document.OfferHistoryDocument;
import com.ofrsystem.offer.mapper.OfferMapper;
import com.ofrsystem.offer.repository.OfferHistoryRepository;
import com.ofrsystem.offer.repository.OfferRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OfferService {

    private final OfferRepository offerRepository;
    private final OfferHistoryRepository offerHistoryRepository;

    private final OfferMapper offerMapper;

    public OfferService(OfferRepository offerRepository, OfferHistoryRepository offerHistoryRepository, OfferMapper offerMapper) {
        this.offerRepository = offerRepository;
        this.offerHistoryRepository = offerHistoryRepository;
        this.offerMapper = offerMapper;
    }

    public OfferDocument saveOffer(CalculationEvent calculationEvent) {
        OfferDocument newOfferDocument = offerMapper.toOfferDocument(calculationEvent);
        offerRepository.findByCandidateId(newOfferDocument.getCandidateId())
                .ifPresent(currentOfferDocument -> {
                    OfferHistoryDocument offerHistoryDocument = offerMapper.toOfferHistoryDocument(currentOfferDocument);
                    offerHistoryRepository.save(offerHistoryDocument);
                    newOfferDocument.setDocId(currentOfferDocument.getDocId());
                });
        offerRepository.save(newOfferDocument);
        return newOfferDocument;
    }

    public OfferDocument getOffer(Long candidateId) {
        return offerRepository.findByCandidateId(candidateId).orElseThrow();
    }

    public List<OfferHistoryDocument> getOfferHistory(Long candidateId) {
        return offerHistoryRepository.findBySnapshotCandidateId(candidateId);
    }

}
