package com.transaction.transactionengine.services.subscriber;

import com.transaction.transactionengine.dto.SubscriberDto;
import com.transaction.transactionengine.entities.Subscribers;

public interface SubscriberService {
    Subscribers validateSubscriber(String subscriberId);
    void addSubscriber(SubscriberDto subscriberDto);
}
