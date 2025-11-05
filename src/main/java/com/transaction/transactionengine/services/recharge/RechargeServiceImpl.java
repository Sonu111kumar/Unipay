package com.transaction.transactionengine.services.recharge;
import com.transaction.transactionengine.dto.RechargeRequest;
import com.transaction.transactionengine.entities.*;
import com.transaction.transactionengine.enums.SubscriberStatus;
import com.transaction.transactionengine.repositories.SubscriberWalletRepository;
import com.transaction.transactionengine.repositories.TransactionHeaderRepository;
import com.transaction.transactionengine.utils.IdGenerator;
import com.transaction.transactionengine.validators.GlobalValidation;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;

@RequiredArgsConstructor
@Service
public class RechargeServiceImpl implements RechargeService{

    private final GlobalValidation globalValidation;
    private final SubscriberWalletRepository subscriberWalletRepository;
    private final IdGenerator idGenerator;
    private final TransactionHeaderRepository transactionHeaderRepository;

    @Transactional
    @Override
    public TransactionHeader processRecharge(RechargeRequest request) {

        Subscribers subscribers = globalValidation.validatePayer(request.getPayerUserId(), SubscriberStatus.Active);

        ChannelUsers channelUsers = globalValidation.validatePayee(request.getPayeeUserId(),"Y");

        ServiceTypes serviceTypes = globalValidation.isValidService(request.getService(),"Y");

        ITNProductProfile itnProductProfile = globalValidation.validateProduct(request.getProductId(),"Y");



        SubscriberWallet subscriberWallet = globalValidation.isValidAmount(request.getAmount(),request.getPayerUserId());
        subscriberWallet.setBalance((long)((subscriberWallet.getBalance()/Math.pow(10,6) - request.getAmount())*Math.pow(10,6)));
        subscriberWalletRepository.save(subscriberWallet);

      TransactionHeader transactionHeader = new TransactionHeader();
      transactionHeader.setTransfer_id(idGenerator.generateTransferId());
      transactionHeader.setPayer_user_id(subscribers.getSubscriberId());
      transactionHeader.setPayee_user_id(channelUsers.getUserId());
      transactionHeader.setTransfer_on(LocalDateTime.now());
      transactionHeader.setTransfer_status("success");
      transactionHeader.setModified_on(ZonedDateTime.now());
      transactionHeader.setProduct_type(itnProductProfile.getProductId().getProductType());
      transactionHeader.setService_provider(itnProductProfile.getProductId().getServiceProvider());
      transactionHeader.setRecharge_type(itnProductProfile.getProductId().getRechargeType());
      transactionHeader.setService_type(serviceTypes.getServiceType());
      transactionHeader.setProduct_id(itnProductProfile.getProductIdValue());
      transactionHeaderRepository.save(transactionHeader);
      return transactionHeader;
    }
}
