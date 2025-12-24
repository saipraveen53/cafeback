package com.example.warehouse;

import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.User;
import com.example.warehouse.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class WarehouseApplication {

    public static void main(String[] args) {
        SpringApplication.run(WarehouseApplication.class, args);
    }

    // ఈ Bean అప్లికేషన్ రన్ అయిన వెంటనే ఎగ్జిక్యూట్ అవుతుంది
    @Bean
    public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // అడ్మిన్ యూజర్ లేకపోతేనే క్రియేట్ చెయ్
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123")); // పాస్‌వర్డ్: admin123
                admin.setRole(Role.WAREHOUSE_MANAGER);
                admin.setOutletName("Head Office");
                userRepository.save(admin);
                System.out.println("Default Admin Created: Username: admin, Password: admin123");
            }
        };
    }
}