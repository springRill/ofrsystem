package com.ofrsystem.offer.controller;

import com.ofrsystem.offer.document.OfferHistoryDocument;
import com.ofrsystem.offer.dto.OfferHistoryResponse;
import com.ofrsystem.offer.dto.OfferResponse;
import com.ofrsystem.offer.mapper.OfferMapper;
import com.ofrsystem.offer.service.OfferService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("api/v1/offer")
public class OfferController {

    private final OfferService offerService;

    private final OfferMapper offerMapper;

    public OfferController(OfferService offerService, OfferMapper offerMapper) {
        this.offerService = offerService;
        this.offerMapper = offerMapper;
    }

    @GetMapping("/{candidateId}")
    public OfferResponse getOffer(@PathVariable Long candidateId) {
        return offerMapper.toOfferResponse(offerService.getOffer(candidateId));
    }

    @GetMapping("/history/{candidateId}")
    public List<OfferHistoryResponse> getOfferHistory(@PathVariable Long candidateId) {
        return offerMapper.toOfferHistoryResponse(offerService.getOfferHistory(candidateId));
    }

}
