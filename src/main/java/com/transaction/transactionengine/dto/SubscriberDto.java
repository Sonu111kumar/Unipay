package com.transaction.transactionengine.dto;

import com.transaction.transactionengine.enums.SubscriberStatus;
import lombok.Data;

@Data
public class SubscriberDto {



    private String firstName;

    private String lastName;

    private String emailId;

    private String msisdn;

    private SubscriberStatus status;
}
