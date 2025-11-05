package com.transaction.transactionengine.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transaction.transactionengine.entities.MoneyTransferServiceChargeDetails;
import com.transaction.transactionengine.entities.ServiceChargeDetailsID;
import org.springframework.stereotype.Repository;

@Repository
public interface MoneyTransferServiceChargeDetailsRepository extends JpaRepository<MoneyTransferServiceChargeDetails,ServiceChargeDetailsID> {

}
