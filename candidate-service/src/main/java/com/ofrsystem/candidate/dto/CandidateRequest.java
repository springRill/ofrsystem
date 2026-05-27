package com.ofrsystem.candidate.dto;

import com.ofrsystem.candidate.model.Skill;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CandidateRequest(Long id,
                               @NotBlank String name,
                               @NotNull Skill skill,
                               @PositiveOrZero Integer yearsExperience,
                               @PositiveOrZero Integer currentSalary) {
}
