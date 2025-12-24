package com.example.warehouse.dto;
import lombok.Data;

@Data
public class UserDto {
    private String username;
    private String password;
    private String role; // "WAREHOUSE_MANAGER", etc.
    private String outletName;
}