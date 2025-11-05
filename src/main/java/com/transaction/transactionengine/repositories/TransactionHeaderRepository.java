package com.transaction.transactionengine.repositories;

import com.transaction.transactionengine.entities.TransactionHeader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionHeaderRepository extends JpaRepository<TransactionHeader,String> {
    @Query(value = "SELECT transfer_id FROM itn_transaction_header ORDER BY transfer_on  DESC LIMIT 1", nativeQuery = true)
    String findLastTransferId();
}
