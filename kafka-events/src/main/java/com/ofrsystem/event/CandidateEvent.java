package com.ofrsystem.event;

import com.ofrsystem.model.Skill;

public record CandidateEvent(Long id,
                             String name,
                             Skill skill,
                             Integer yearsExperience,
                             Integer currentSalary){
}
