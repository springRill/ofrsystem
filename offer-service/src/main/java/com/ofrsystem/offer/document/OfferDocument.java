package com.ofrsystem.offer.document;

import com.ofrsystem.model.Skill;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("offer")
@Data
public class OfferDocument {

    @Id
    private String docId;

    private Long candidateId;
    private String candidateName;
    private Skill candidateSkill;
    private Integer candidateYearsExperience;
    private Integer candidateCurrentSalary;
    private Integer candidateOfferSalary;

}
