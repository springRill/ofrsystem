package com.ofrsystem.offer.kafka.consumer;

import com.ofrsystem.event.CalculationEvent;
import com.ofrsystem.offer.document.OfferDocument;
import com.ofrsystem.offer.service.OfferService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CalculationConsumer {

    private final String CALCULATION_COMPLETED_TOPIC = "CalculationCompletedEvent";

    private final OfferService offerService;

    public CalculationConsumer(OfferService offerService) {
        this.offerService = offerService;
    }

    @KafkaListener(topics = CALCULATION_COMPLETED_TOPIC, groupId = "calculation-group")
    public void consumeCandidate(CalculationEvent calculationEvent) {
        log.info("consume calculationEvent: {}", calculationEvent);
        OfferDocument offerDocument = offerService.saveOffer(calculationEvent);
    }
}
