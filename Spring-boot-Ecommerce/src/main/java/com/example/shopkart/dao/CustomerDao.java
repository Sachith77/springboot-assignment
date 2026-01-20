package com.example.shopkart.dao;

import com.example.shopkart.entity.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface CustomerDao extends MongoRepository<Customer, String> {
    Optional<Customer> findByHandle(String handle);
}
