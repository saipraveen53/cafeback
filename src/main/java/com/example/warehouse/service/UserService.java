package com.example.warehouse.service;

import com.example.warehouse.dto.UserDto;
import com.example.warehouse.entity.User;

public interface UserService {
    User createUser(UserDto userDto);
    User findByUsername(String username);
}