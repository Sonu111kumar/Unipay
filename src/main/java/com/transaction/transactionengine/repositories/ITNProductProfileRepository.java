package com.transaction.transactionengine.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transaction.transactionengine.entities.ITNProductProfile;
import com.transaction.transactionengine.entities.ProductID;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ITNProductProfileRepository extends JpaRepository<ITNProductProfile, ProductID> {
    Optional<ITNProductProfile> findByProductIdValue(String productID);
    Optional<ITNProductProfile> findByProductIdValueAndStatus(String productId, String status);
}
