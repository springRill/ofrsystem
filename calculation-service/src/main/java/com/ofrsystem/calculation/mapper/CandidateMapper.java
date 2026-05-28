package com.ofrsystem.calculation.mapper;


import com.ofrsystem.calculation.model.Candidate;
import com.ofrsystem.event.CalculationEvent;
import com.ofrsystem.event.CandidateEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CandidateMapper {

    Candidate toCandidate(CandidateEvent candidateEvent);

/*
    @Mapping(source = "candidate.id", target = "candidateId")
    @Mapping(source = "candidate.name", target = "candidateName")
    @Mapping(source = "candidate.skill", target = "candidateSkill")
    @Mapping(source = "candidate.yearsExperience", target = "candidateYearsExperience")
    @Mapping(source = "candidate.currentSalary", target = "candidateCurrentSalary")
    @Mapping(source = "offerSalary", target = "candidateOfferSalary")
    CalculationEvent toOfferCalculationEvent(Candidate candidate, Integer offerSalary);
*/

    @Mapping(source = "candidate.id", target = "candidateEvent.id")
    @Mapping(source = "candidate.name", target = "candidateEvent.name")
    @Mapping(source = "candidate.skill", target = "candidateEvent.skill")
    @Mapping(source = "candidate.yearsExperience", target = "candidateEvent.yearsExperience")
    @Mapping(source = "candidate.currentSalary", target = "candidateEvent.currentSalary")
    @Mapping(source = "offerSalary", target = "offerSalary")
    CalculationEvent toCalculationEvent(Candidate candidate, Integer offerSalary);

}
