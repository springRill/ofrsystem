package com.ofrsystem.candidate.service;

import com.ofrsystem.candidate.dto.CandidateRequest;
import com.ofrsystem.candidate.dto.CandidateResponse;
import com.ofrsystem.candidate.entity.Candidate;
import com.ofrsystem.candidate.mapper.CandidateMapper;
import com.ofrsystem.candidate.repository.CandidateRepository;
import com.ofrsystem.event.CandidateEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CandidateService {

    private final static String CANDIDATE_CREATE_TOPIC = "CandidateCreatedEvent";

    private final CandidateRepository candidateRepository;

    private final CandidateMapper candidateMapper;

    private final KafkaTemplate<String, CandidateEvent> kafkaTemplate;


    public CandidateService(CandidateRepository candidateRepository, CandidateMapper candidateMapper, KafkaTemplate<String, CandidateEvent> kafkaTemplate) {
        this.candidateRepository = candidateRepository;
        this.candidateMapper = candidateMapper;
        this.kafkaTemplate = kafkaTemplate;
    }

    public CandidateResponse processCandidate(CandidateRequest candidateRequest) {
        Candidate candidate = candidateRepository.save(candidateMapper.toEntity(candidateRequest));
        kafkaTemplate.send(CANDIDATE_CREATE_TOPIC, candidateMapper.toEvent(candidate));
        return candidateMapper.toResponse(candidate);
    }

}
