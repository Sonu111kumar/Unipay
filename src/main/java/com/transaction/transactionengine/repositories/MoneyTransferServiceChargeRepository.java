package com.transaction.transactionengine.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transaction.transactionengine.entities.MoneyTransferServiceCharge;
import org.springframework.stereotype.Repository;

@Repository
public interface MoneyTransferServiceChargeRepository extends JpaRepository<MoneyTransferServiceCharge, String>  {
}
