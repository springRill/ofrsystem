package com.ofrsystem.offer.document;

import com.ofrsystem.model.Skill;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document("offer")
@Data
public class OfferDocument {

    @Id
    private String docId;

    private Candidate candidate;
    private Integer offerSalary;

    @Data
    public static class Candidate {
        @Field("candidateId")
        private Long id;
        private String name;
        private Skill skill;
        private Integer yearsExperience;
        private Integer currentSalary;
    }


/*
    private Long candidateId;
    private String candidateName;
    private Skill candidateSkill;
    private Integer candidateYearsExperience;
    private Integer candidateCurrentSalary;
    private Integer candidateOfferSalary;
*/

}
