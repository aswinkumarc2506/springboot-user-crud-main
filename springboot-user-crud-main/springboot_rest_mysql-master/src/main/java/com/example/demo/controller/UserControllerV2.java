package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.impl.UserServiceImplV2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/users")
public class UserControllerV2 {

    @Autowired
    private UserServiceImplV2 userService;

    // -------- GET ALL USERS --------
    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    // -------- GET USER BY ID --------
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        try {
            User user = userService.getUserById(id);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // -------- CREATE USER --------
    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody User user) {

        // Check if name is empty or null
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid name: name cannot be empty");
        }
        // Convert name to uppercase if it's in lowercase
        if (!user.getName().equals(user.getName().toUpperCase())) {
            user.setName(user.getName().toUpperCase());
        }
        // Check if email is empty or null
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid email: email cannot be empty");
        }
        // -------------------------❌ Email with space (aswin @gmail.com)----------------
        if (user.getEmail().contains(" ")) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid email: spaces are not allowed");
        }
        // Check if email has proper structure (contains @ and domain with .)
        if (!user.getEmail().contains("@") || !user.getEmail().contains(".")) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid email: email must have proper structure like name@domain.com");
        }
        // Check if email has valid domain extension
        String[] emailParts = user.getEmail().split("@");
        if (emailParts.length != 2 || !emailParts[1].contains(".")) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid email: email must have valid domain like @gmail.com");
        }

        try {
            User savedUser = userService.saveUser(user);
            return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // -------- UPDATE USER --------
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable Long id,
            @RequestBody User userData) {

        // Check if name is empty or null
        if (userData.getName() == null || userData.getName().trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid name: name cannot be empty");
        }
        // Convert name to uppercase if it's in lowercase
        if (!userData.getName().equals(userData.getName().toUpperCase())) {
            userData.setName(userData.getName().toUpperCase());
        }
        // Check if email is empty or null
        if (userData.getEmail() == null || userData.getEmail().trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid email: email cannot be empty");
        }
        if (userData.getEmail().contains(" ")) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid email: spaces are not allowed");
        }
        // Check if email has proper structure (contains @ and domain with .)
        if (!userData.getEmail().contains("@") || !userData.getEmail().contains(".")) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid email: email must have proper structure like name@domain.com");
        }
        // Check if email has valid domain extension
        String[] emailParts = userData.getEmail().split("@");
        if (emailParts.length != 2 || !emailParts[1].contains(".")) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid email: email must have valid domain like @gmail.com");
        }

        try {
            User updatedUser = userService.updateUser(id, userData);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // -------- DELETE USER --------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            User deletedUser = userService.deleteUserById(id);
            String message = "User ID: " + deletedUser.getId() + ", Name: " + deletedUser.getName() + ", Email: " + deletedUser.getEmail() + " deleted successfully";
            return ResponseEntity.ok(message);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // -------- PATCH UPDATE EMAIL --------
    @PatchMapping("/{id}/email")
    public ResponseEntity<?> updateEmail(@PathVariable Long id,
                                         @RequestBody User user) {
        try {
            // Check if email is empty or null
            if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Invalid email: email cannot be empty");
            }
            // Check if email contains spaces
            if (user.getEmail().contains(" ")) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Invalid email: spaces are not allowed");
            }
            // Check if email has proper structure (contains @ and domain with .)
            if (!user.getEmail().contains("@") || !user.getEmail().contains(".")) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Invalid email: email must have proper structure like name@domain.com");
            }
            // Check if email has valid domain extension
            String[] emailParts = user.getEmail().split("@");
            if (emailParts.length != 2 || !emailParts[1].contains(".")) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Invalid email: email must have valid domain like @gmail.com");
            }
            User updatedUser = userService.updateEmail(id, user.getEmail());
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // -------- PATCH UPDATE NAME --------
    @PatchMapping("/{id}/name")
    public ResponseEntity<?> updateName(@PathVariable Long id,
                                        @RequestBody User user) {
        try {
            // Check if name is empty or null
            if (user.getName() == null || user.getName().trim().isEmpty()) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Invalid name: name cannot be empty");
            }
            // Convert name to uppercase if it's in lowercase
            if (!user.getName().equals(user.getName().toUpperCase())) {
                user.setName(user.getName().toUpperCase());
            }
            User existingUser = userService.getUserById(id);
            existingUser.setName(user.getName());
            User updatedUser = userService.updateUser(id, existingUser);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // -------- DELETE ALL USERS --------
    @DeleteMapping
    public ResponseEntity<String> deleteAllUsers() {
        try {
            userService.deleteAllUsers();
            return ResponseEntity.ok("All users deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

    // -------- SIMPLE CHECK --------
    @GetMapping("/ping")
    public String ping() {
        return "UserControllerV2 is working";
    }
}
