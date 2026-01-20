package com.example.shopkart.dao;

import com.example.shopkart.entity.PurchaseLineItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface PurchaseLineItemDao extends MongoRepository<PurchaseLineItem, String> {
    List<PurchaseLineItem> findByPurchaseId(String purchaseId);
}
