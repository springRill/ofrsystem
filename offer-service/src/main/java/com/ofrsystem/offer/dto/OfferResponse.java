package com.ofrsystem.offer.dto;

import com.ofrsystem.model.Skill;

public record OfferResponse(String candidateName,
                            Skill candidateSkill,
                            Integer candidateYearsExperience,
                            Integer candidateCurrentSalary,
                            Integer candidateOfferSalary) {
}
