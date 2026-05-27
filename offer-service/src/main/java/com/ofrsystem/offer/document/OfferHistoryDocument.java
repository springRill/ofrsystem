package com.ofrsystem.offer.document;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document("offer_history")
@Data
public class OfferHistoryDocument {

    @Id
    private String historyId;

    private Date changedAt;
    private OfferDocument snapshot;

}
