package com.example.shopkart.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "merchandise")
public class Merchandise {
    @Id
    private String id;
    private String title;
    private String details;
    private Double cost;
    private Integer inventory;
}
