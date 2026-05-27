package com.ofrsystem.calculation.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record Candidate(@NotNull Long id,
                        @NotBlank String name,
                        @NotNull Skill skill,
                        @PositiveOrZero Integer yearsExperience,
                        @PositiveOrZero Integer currentSalary) {
}
