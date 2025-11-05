package com.transaction.transactionengine.services.customer;

import com.transaction.transactionengine.entities.ChannelUsers;
import com.transaction.transactionengine.entities.ITNProductProfile;
import com.transaction.transactionengine.entities.Subscribers;
import com.transaction.transactionengine.entities.ThresholdsProfiles;

public interface CustomerService {

    ChannelUsers validateChannelUser(String userId);
    ITNProductProfile validateProductProfile(String productCode);
    boolean validateThresholds(String userId);
    ThresholdsProfiles fetchThresholdsProfile(String userId);
}
