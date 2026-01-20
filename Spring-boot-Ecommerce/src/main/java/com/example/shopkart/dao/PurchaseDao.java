package com.example.shopkart.dao;

import com.example.shopkart.entity.Purchase;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface PurchaseDao extends MongoRepository<Purchase, String> {
    List<Purchase> findByCustomerId(String customerId);
}
