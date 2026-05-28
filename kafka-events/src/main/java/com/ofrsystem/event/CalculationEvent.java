package com.ofrsystem.event;

import com.ofrsystem.model.Skill;

public record CalculationEvent(CandidateEvent candidateEvent,
                               Integer offerSalary) {
}
/*
public record CalculationEvent(Long candidateId,
                               String candidateName,
                               Skill candidateSkill,
                               Integer candidateYearsExperience,
                               Integer candidateCurrentSalary,
                               Integer candidateOfferSalary) {
}
*/
