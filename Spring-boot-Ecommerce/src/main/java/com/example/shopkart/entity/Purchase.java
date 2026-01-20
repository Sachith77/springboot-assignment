package com.example.shopkart.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "purchases")
public class Purchase {
    @Id
    private String id;
    private String customerId;
    private Double grandTotal;
    private String currentStatus;
    private Instant placedAt;
}
