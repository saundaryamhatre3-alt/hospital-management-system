
package com.example.hospitalmanagement.config;

import com.example.hospitalmanagement.entity.User;
import com.example.hospitalmanagement.enums.Role;
import com.example.hospitalmanagement.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (!userRepository.existsByEmail("admin@gmail.com")) {

                String adminPassword = System.getenv("ADMIN_PASSWORD");

                if (adminPassword == null || adminPassword.isBlank()) {
                    throw new IllegalStateException(
                        "ADMIN_PASSWORD environment variable is not set"
                    );
                }

                User admin = new User();

                admin.setName("Admin");
                admin.setEmail("admin@gmail.com");
                admin.setPassword(
                    passwordEncoder.encode(adminPassword)
                );
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);

                System.out.println("ADMIN ACCOUNT CREATED!");
            }
        };
    }
}

