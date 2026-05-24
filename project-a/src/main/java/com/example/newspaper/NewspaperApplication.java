package com.example.newspaper;

import com.example.newspaper.entity.Admin;
import com.example.newspaper.repository.AdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class NewspaperApplication {
    public static void main(String[] args) {
        SpringApplication.run(NewspaperApplication.class, args);
    }

    @Bean
    public CommandLineRunner initAdmin(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            adminRepository.findByUsername("admin").ifPresentOrElse(
                    a -> {
                        a.setPassword(passwordEncoder.encode("admin123"));
                        adminRepository.save(a);
                        System.out.println(">>> Admin password reset to 'admin123'");
                    },
                    () -> {
                        Admin admin = new Admin();
                        admin.setUsername("admin");
                        admin.setPassword(passwordEncoder.encode("admin123"));
                        adminRepository.save(admin);
                        System.out.println(">>> Admin user created with password 'admin123'");
                    }
            );
        };
    }
}