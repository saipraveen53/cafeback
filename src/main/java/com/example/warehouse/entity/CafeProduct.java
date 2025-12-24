package com.example.warehouse.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class CafeProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double price;
    // Link to an outlet if products are outlet-specific
    private String outletName; 
}