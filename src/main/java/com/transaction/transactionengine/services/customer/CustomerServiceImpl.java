package com.transaction.transactionengine.services.customer;

import com.transaction.transactionengine.entities.ChannelUsers;
import com.transaction.transactionengine.entities.ITNProductProfile;

import com.transaction.transactionengine.entities.ThresholdsProfiles;
import com.transaction.transactionengine.exceptions.InvalidChannelUserException;

import com.transaction.transactionengine.repositories.ChannelUsersRepository;
import com.transaction.transactionengine.repositories.ITNProductProfileRepository;
import com.transaction.transactionengine.repositories.ThresholdsProfilesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService{


    ChannelUsersRepository channelUsersRepository;
    ThresholdsProfilesRepository thresholdsProfilesRepository;
    ITNProductProfileRepository itnProductProfileRepository;



    @Override
    public ChannelUsers validateChannelUser(String userId) {
        return channelUsersRepository.findByUserId(userId)
                .filter(u -> u.isEnabled())
                .orElseThrow(() -> new InvalidChannelUserException("Invalid channel user"));
    }

    @Override
    public ITNProductProfile validateProductProfile(String productId) {
        return itnProductProfileRepository.findByProductIdValue(productId)
                .orElseThrow(() -> new RuntimeException("Invalid product profile"));
    }

    @Override
    public boolean validateThresholds(String Thres_Profile_id) {
        ThresholdsProfiles profile = thresholdsProfilesRepository.findByThresProfileId(Thres_Profile_id)
                .orElseThrow(() -> new RuntimeException("Threshold profile not found"));

        // Example logic: check if user crossed limits
        if (profile.getDailyCount() > profile.getDailyLimit()) {
            throw new RuntimeException("Daily threshold exceeded");
        }
        return true;
    }

    @Override
    public ThresholdsProfiles fetchThresholdsProfile(String Thres_Profile_id) {
        return thresholdsProfilesRepository.findByThresProfileId(Thres_Profile_id)
                .orElseThrow(() -> new RuntimeException("Threshold profile not found"));
    }
}
