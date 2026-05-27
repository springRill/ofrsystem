package com.ofrsystem.candidate.entity;

import com.ofrsystem.candidate.model.Skill;
import jakarta.persistence.*;
import lombok.*;

@Entity(name = "candidate")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Skill skill;

    @Column(name = "years_experience")
    private Integer yearsExperience;

    @Column(name = "current_salary")
    private Integer currentSalary;

}
