package com.transaction.transactionengine.services.recharge;

import com.transaction.transactionengine.dto.RechargeRequest;
import com.transaction.transactionengine.entities.TransactionHeader;

public interface RechargeService {
   TransactionHeader processRecharge(RechargeRequest request);
}
