package com.ofrsystem.candidate.mapper;

import com.ofrsystem.candidate.dto.CandidateRequest;
import com.ofrsystem.candidate.dto.CandidateResponse;
import com.ofrsystem.candidate.entity.Candidate;
import com.ofrsystem.event.CandidateEvent;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CandidateMapper {

    Candidate toEntity(CandidateRequest request);

    CandidateResponse toResponse(Candidate candidate);

    CandidateEvent toEvent(Candidate candidate);

}
