package com.ofrsystem.offer.dto;

import com.ofrsystem.offer.document.OfferDocument;

import java.util.Date;

public record OfferHistoryResponse(Date changedAt,
                                   OfferResponse snapshot) {
}
