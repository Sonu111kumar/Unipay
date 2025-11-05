package com.transaction.transactionengine.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transaction.transactionengine.entities.ProductCommissions;
import org.springframework.stereotype.Repository;
import com.transaction.transactionengine.entities.ProductCommissionsID;

@Repository
public interface ProductCommissionsRepository extends JpaRepository<ProductCommissions,ProductCommissionsID>{
}
