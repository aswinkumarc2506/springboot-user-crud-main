package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.impl.UserServiceImplV1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserControllerV1 {

    @Autowired
    private UserServiceImplV1 userService;

    @Autowired
    private UserRepository userRepository;

    // GET ALL
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // POST
    @PostMapping
    public ResponseEntity<?> saveUser(@RequestBody User user) {
        // Check if name is empty or null
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid name: name cannot be empty");
        }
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
        return new ResponseEntity<>(userService.saveUser(user), HttpStatus.CREATED);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id,
                                        @RequestBody User user) {
        // Check if name is empty or null
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid name: name cannot be empty");
        }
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
        return ResponseEntity.ok(userService.updateUser(id, user));
    }

    // PATCH
    @PatchMapping("/{id}/email")
    public ResponseEntity<?> updateEmail(@PathVariable Long id,
                                         @RequestBody User user) {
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
        return ResponseEntity.ok(userService.updateEmail(id, user.getEmail()));
    }

    // PATCH - UPDATE NAME
    @PatchMapping("/{id}/name")
    public ResponseEntity<?> updateName(@PathVariable Long id,
                                        @RequestBody User user) {
        // Check if name is empty or null
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid name: name cannot be empty");
        }
        User existingUser = userService.getUserById(id);
        existingUser.setName(user.getName());
        return ResponseEntity.ok(userService.updateUser(id, existingUser));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        User deletedUser = userService.deleteUserById(id);
        String message = "User ID: " + deletedUser.getId() + ", Name: " + deletedUser.getName() + ", Email: " + deletedUser.getEmail() + " deleted successfully";
        return ResponseEntity.ok(message);
    }

    // DELETE ALL
    @DeleteMapping
    public ResponseEntity<String> deleteAllUsers() {
        userService.deleteAllUsers();
        return ResponseEntity.ok("All users deleted successfully");
    }
}
