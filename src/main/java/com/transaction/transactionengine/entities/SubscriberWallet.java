package com.transaction.transactionengine.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;

@Entity
@Data
@Table(name="itn_subscriber_wallet")
public class SubscriberWallet {
    @Id
    private String wallet_id;
    @Column(name = "subscriber_id")
    private String subscriberId;
    private String user_type ;
    private String msisdn ;
    private String wallet_type;
    private long prev_balance ;
    private long balance ;
    private long net_credit ;
    private long net_debit;
    private String last_transation_type ;
    private String last_transation_id ;
    private String status ;
    private long wallet_limit ;
    private LocalDateTime last_transation_on ;
    private String operator_Code ;
    private LocalDateTime first_transation_on ;
}
