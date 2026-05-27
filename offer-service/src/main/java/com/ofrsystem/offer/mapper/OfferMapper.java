package com.ofrsystem.offer.mapper;

import com.ofrsystem.event.CalculationEvent;
import com.ofrsystem.offer.document.OfferDocument;
import com.ofrsystem.offer.document.OfferHistoryDocument;
import com.ofrsystem.offer.dto.OfferHistoryResponse;
import com.ofrsystem.offer.dto.OfferResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface OfferMapper {

    OfferDocument toOfferDocument(CalculationEvent calculationEvent);

    @Mapping(source = "offerDocument", target = "snapshot")
    @Mapping(target = "changedAt", expression = "java(new java.util.Date())")
    OfferHistoryDocument toOfferHistoryDocument(OfferDocument offerDocument);

    OfferResponse toOfferResponse(OfferDocument offerDocument);

    List<OfferHistoryResponse> toOfferHistoryResponse(List<OfferHistoryDocument> offerHistoryDocument);
}
