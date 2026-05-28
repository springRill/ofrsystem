package com.ofrsystem.calculation.kafka.consumer;

import com.ofrsystem.calculation.kafka.producer.CalculationProducer;
import com.ofrsystem.calculation.mapper.CandidateMapper;
import com.ofrsystem.calculation.model.Candidate;
import com.ofrsystem.calculation.service.CalculationService;
import com.ofrsystem.event.CalculationEvent;
import com.ofrsystem.event.CandidateEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CandidateConsumer {

    private final static String CANDIDATE_CREATE_TOPIC = "CandidateCreatedEvent";

    private final CandidateMapper candidateMapper;

    private final CalculationService calculationService;
    private final CalculationProducer calculationProducer;

    public CandidateConsumer(CandidateMapper candidateMapper, CalculationService calculationService, CalculationProducer calculationProducer) {
        this.candidateMapper = candidateMapper;
        this.calculationService = calculationService;
        this.calculationProducer = calculationProducer;
    }

    @KafkaListener(topics = CANDIDATE_CREATE_TOPIC, groupId = "candidate-group")
    public void consumeCandidate(CandidateEvent candidateEvent) {
        log.info("consume candidateEvent: {}", candidateEvent);
        Candidate candidate = candidateMapper.toCandidate(candidateEvent);
        Integer offerSalary = calculationService.calculate(candidate);
        CalculationEvent calculationEvent = candidateMapper.toCalculationEvent(candidate, offerSalary);
        calculationProducer.produceCalculationEvent(calculationEvent);
    }
}
