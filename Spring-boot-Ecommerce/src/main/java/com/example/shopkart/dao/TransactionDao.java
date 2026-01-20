package com.example.shopkart.dao;

import com.example.shopkart.entity.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface TransactionDao extends MongoRepository<Transaction, String> {
    Optional<Transaction> findByPurchaseId(String purchaseId);
    Optional<Transaction> findByGatewayOrderRef(String gatewayOrderRef);
}
