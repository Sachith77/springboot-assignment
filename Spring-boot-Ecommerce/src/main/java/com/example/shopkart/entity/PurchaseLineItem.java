package com.example.shopkart.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "purchase_line_items")
public class PurchaseLineItem {
    @Id
    private String id;
    private String purchaseId;
    private String merchandiseId;
    private Integer qty;
    private Double unitCost;
}
