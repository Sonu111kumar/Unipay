package com.transaction.transactionengine.services.authentication;

import com.transaction.transactionengine.dto.RegisterRequest;
import com.transaction.transactionengine.dto.ChannelUserDto;

public interface AuthenticationService {
    ChannelUserDto createCustomer(RegisterRequest registerRequest);
    boolean hasCustomerWithEmail(String email);

}
