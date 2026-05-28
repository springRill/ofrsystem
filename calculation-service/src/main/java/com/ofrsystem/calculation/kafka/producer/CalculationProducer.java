package com.ofrsystem.calculation.kafka.producer;

import com.ofrsystem.event.CalculationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CalculationProducer {

    private final static String CALCULATION_COMPLETED_TOPIC = "CalculationCompletedEvent";

    private final KafkaTemplate<String, CalculationEvent> kafkaTemplate;

    public CalculationProducer(KafkaTemplate<String, CalculationEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void produceCalculationEvent(CalculationEvent calculationEvent) {
        log.info("produce calculationEvent: {}", calculationEvent);
        kafkaTemplate.send(CALCULATION_COMPLETED_TOPIC, calculationEvent);
    }
}
