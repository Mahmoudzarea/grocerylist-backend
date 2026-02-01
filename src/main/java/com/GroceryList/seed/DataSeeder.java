package com.GroceryList.seed;

import com.GroceryList.entities.Role;
import com.GroceryList.entities.User;
import com.GroceryList.repositories.RoleRepository;
import com.GroceryList.repositories.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(
            RoleRepository roleRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            // ---------- ROLES ----------
            Role adminRole = roleRepository.findByName("ADMIN")
                    .orElseGet(() -> roleRepository.save(new Role("ADMIN")));

            Role userRole = roleRepository.findByName("USER")
                    .orElseGet(() -> roleRepository.save(new Role("USER")));

            // ---------- ADMIN USER ----------
            userRepository.findByUsername("admin")
                    .orElseGet(() -> {
                        User admin = new User();
                        admin.setUsername("admin");
                        admin.setEmail("admin@grocery.com");
                        admin.setPasswordHash(passwordEncoder.encode("admin123"));
                        admin.setEnabled(true);
                        admin.setRoles(Set.of(adminRole));
                        return userRepository.save(admin);
                    });

            // ---------- NORMAL USER ----------
            userRepository.findByUsername("mahmoud")
                    .orElseGet(() -> {
                        User user = new User();
                        user.setUsername("mahmoud");
                        user.setEmail("mahmoud@grocery.com");
                        user.setPasswordHash(passwordEncoder.encode("1234"));
                        user.setEnabled(true);
                        user.setRoles(Set.of(userRole));
                        return userRepository.save(user);
                    });

            System.out.println(" Default roles & users ensured (admin + user)");
        };
    }
}
