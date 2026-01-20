package com.example.shopkart.dao;

import com.example.shopkart.entity.ShoppingBasketEntry;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface ShoppingBasketDao extends MongoRepository<ShoppingBasketEntry, String> {
    List<ShoppingBasketEntry> findByCustomerId(String customerId);
    Optional<ShoppingBasketEntry> findByCustomerIdAndMerchandiseId(String customerId, String merchandiseId);
    void deleteByCustomerId(String customerId);
}
