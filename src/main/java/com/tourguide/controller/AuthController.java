package com.tourguide.controller;

import com.tourguide.model.User;
import com.tourguide.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private UserService userService;

    // Register
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User createdUser = userService.registerUser(user);
            // Remove password from response
            createdUser.setPassword(null);
            return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
        }
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        
        // Debug: Check if user exists
        Optional<User> userExists = userService.getUserByUsername(username);
        if (userExists.isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "User not found");
            return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
        }
        
        Optional<User> userOpt = userService.loginUser(username, password);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // Remove password from response
            user.setPassword(null);
            return new ResponseEntity<>(user, HttpStatus.OK);
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid password");
            return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
        }
    }
    


    // Get current user by ID
    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
            .map(user -> {
                user.setPassword(null);
                return new ResponseEntity<>(user, HttpStatus.OK);
            })
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}

