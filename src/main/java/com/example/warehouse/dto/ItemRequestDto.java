package com.example.warehouse.dto;
import lombok.Data;

@Data
public class ItemRequestDto {
    private String itemName;
    private int quantity;
}