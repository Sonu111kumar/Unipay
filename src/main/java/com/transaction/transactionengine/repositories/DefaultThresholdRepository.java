package com.transaction.transactionengine.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transaction.transactionengine.entities.DefaultThreshold;
import org.springframework.stereotype.Repository;

@Repository
public interface DefaultThresholdRepository extends JpaRepository<DefaultThreshold, String> {

}
