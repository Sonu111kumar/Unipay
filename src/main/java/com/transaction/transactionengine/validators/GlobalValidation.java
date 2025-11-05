package com.transaction.transactionengine.validators;

import com.transaction.transactionengine.entities.*;
import com.transaction.transactionengine.enums.SubscriberStatus;
import com.transaction.transactionengine.exceptions.*;
import com.transaction.transactionengine.repositories.*;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class GlobalValidation {

    private final ServiceTypesRepository serviceTypesRepository;
    private final SubscriberRepository subscriberRepository;
    private final ChannelUsersRepository channelUsersRepository;
    private final ITNProductProfileRepository itnProductProfileRepository;
    private final SubscriberWalletRepository subscriberWalletRepository;


    public ServiceTypes isValidService(String serviceName,String status) {

       ServiceTypes serviceTypes  = serviceTypesRepository.findByServiceNameAndStatus(serviceName,status)
                .orElseThrow(() -> new InvalidServiceException("Invalid Service Types"));
       return serviceTypes;
    }

    public Subscribers validatePayer(String payerUserId, SubscriberStatus status){
        Subscribers subscribers = subscriberRepository.findBySubscriberIdAndStatus(payerUserId,status)
                .orElseThrow(() -> new InvalidSubscriberException("Invalid Payer"));
        return subscribers;
    }

    public ChannelUsers validatePayee(String payeeUserId, String status){
        ChannelUsers channelUsers = channelUsersRepository.findByUserIdAndStatus(payeeUserId,status)
                .orElseThrow(() -> new InvalidChannelUserException("Invalid Payee"));
        return channelUsers;
    }

    public ITNProductProfile validateProduct(String productId,String status){

         ITNProductProfile itnProductProfile = itnProductProfileRepository.findByProductIdValueAndStatus(productId,status)
                 .orElseThrow(() -> new InvalidProductException("Invalid Product Id"));
         System.out.println("modified on" + itnProductProfile.getModifiedOn());
         return itnProductProfile;
    }

    public SubscriberWallet isValidAmount(double amount, String subscriberId) {
        SubscriberWallet subscriberWallet = subscriberWalletRepository.findBySubscriberId(subscriberId)
                .orElseThrow(() -> new InvalidAmountException("Payer Wallet not found"));

        long storedBalance = subscriberWallet.getBalance();
        double currentBalance = storedBalance/Math.pow(10,6);
        if(amount <= 0){
            throw new InvalidAmountException("Invalid amount: must be greater than zero");
        }
        if (currentBalance - amount < 0){
            throw new InvalidAmountException("Insufficient balance for this transaction");
        }

        return subscriberWallet;
    }

    public void validateThresholds(Subscribers subscribers, ChannelUsers channelUsers){

          ThresholdsProfiles subscriberThresholdsProfiles = subscribers.getThresholdsProfiles();
          ThresholdsProfiles channelUserThresholdsProfiles = channelUsers.getThresholdsProfiles();
          ThresholdsProfileDetails subscriberThresholdsProfilesDetails =


    }

}

