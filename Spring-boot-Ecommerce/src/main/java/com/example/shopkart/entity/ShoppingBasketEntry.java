package com.example.shopkart.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "shopping_basket")
public class ShoppingBasketEntry {
    @Id
    private String id;
    private String customerId;
    private String merchandiseId;
    private Integer qty;
}
