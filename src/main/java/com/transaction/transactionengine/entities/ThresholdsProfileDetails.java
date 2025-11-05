package com.transaction.transactionengine.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="itn_thresholds_profile_dtls")
public class ThresholdsProfileDetails {
    @Id
    private String thres_profile_dtls_id;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "thres_profile_id",unique = true)
    private ThresholdsProfiles thresholdsProfiles ;
    private String group_id ;
    private long payer_count ;
    private long payer_amt ;
    private long payee_count;
    private long payee_amt ;
}
