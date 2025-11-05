package com.transaction.transactionengine.repositories;

import com.transaction.transactionengine.entities.ThresholdsProfileDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ThresholdsProfileDetailsRepository extends JpaRepository<ThresholdsProfileDetails,String> {

    Optional<ThresholdsProfileDetails> findByThresholdsProfiles(String s);
}
