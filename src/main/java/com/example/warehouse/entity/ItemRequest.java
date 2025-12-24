package com.example.warehouse.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class ItemRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private int quantity;
    private String status; // PENDING, ACCEPTED, REJECTED
    
    @ManyToOne
    private User requester; // Who asked for it (Worker/Manager)

    private LocalDateTime requestTime;
}