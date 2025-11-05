package com.transaction.transactionengine.repositories;

import com.transaction.transactionengine.entities.ServiceChargeDetailsID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.transaction.transactionengine.entities.ServiceChargeDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceChargeDetailsRepository extends JpaRepository<ServiceChargeDetails, ServiceChargeDetailsID> {
}
