package com.ofrsystem.offer.dto;

import com.ofrsystem.model.Skill;

public record OfferResponse(String name,
                            Skill skill,
                            Integer yearsExperience,
                            Integer currentSalary,
                            Integer offerSalary) {
}
