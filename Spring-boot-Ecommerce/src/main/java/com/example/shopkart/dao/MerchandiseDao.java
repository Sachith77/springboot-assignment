package com.example.shopkart.dao;

import com.example.shopkart.entity.Merchandise;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MerchandiseDao extends MongoRepository<Merchandise, String> {
}
