package com.example.warehouse.service.impl;

import com.example.warehouse.dto.UserDto;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.User;
import com.example.warehouse.repository.UserRepository;
import com.example.warehouse.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder; 

    @Override
    @Transactional
    public User createUser(UserDto userDto) {
        User user = new User();
        user.setUsername(userDto.getUsername());
        // పాస్‌వర్డ్ ని ఎన్‌క్రిప్ట్ చేస్తున్నాం
        user.setPassword(passwordEncoder.encode(userDto.getPassword())); 
        
        // Role ని String నుండి Enum కి మారుస్తున్నాం
        // జాగ్రత్త: userDto.getRole() లో స్పెల్లింగ్ కరెక్ట్ గా ఉండాలి (Ex: WAREHOUSE_MANAGER)
        user.setRole(Role.valueOf(userDto.getRole()));
        
        user.setOutletName(userDto.getOutletName());
        return userRepository.save(user);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}