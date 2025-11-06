package com.transaction.transactionengine.repositories;


import com.transaction.transactionengine.entities.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WalletRepository extends JpaRepository<Wallet,String> {

    Optional<Wallet> findByUserId(String s);
}
