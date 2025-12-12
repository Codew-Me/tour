package com.tourguide;

import com.tourguide.model.User;
import com.tourguide.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TourGuideApplication implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    public static void main(String[] args) {
        SpringApplication.run(TourGuideApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Create admin user if it doesn't exist
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("123");
            admin.setEmail("admin@tourguide.com");
            admin.setFullName("Administrator");
            admin.setRole("ADMIN");
            userRepository.save(admin);
            System.out.println("Admin user created successfully!");
        }
    }
}

