
package com.employee.employeemanagementsystem.config;

import com.employee.employeemanagementsystem.entity.User;
import com.employee.employeemanagementsystem.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (!userRepository.existsByUsername("admin")) {

                User admin = new User();

                admin.setUsername("admin");
                admin.setEmail("admin@worksphere.com");
                admin.setPassword(
                        passwordEncoder.encode("Admin@12345"));
                admin.setRole("ADMIN");

                userRepository.save(admin);

                System.out.println("ADMIN ACCOUNT CREATED SUCCESSFULLY!");
            }
        };
    }
}
