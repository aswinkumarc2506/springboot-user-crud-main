package com.example.demo.service.impl;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImplV1 {

    @Autowired
    private UserRepository userRepository;

    // GET ALL
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // GET BY ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));
    }

    // SAVE (EMAIL UNIQUE CHECK)
    public User saveUser(User user) {
        userRepository.findByEmail(user.getEmail())
                .ifPresent(u -> {
                    throw new RuntimeException("Email already exists");
                });

        return userRepository.save(user);
    }

    // DELETE
    public User deleteUserById(Long id) {
        User user = getUserById(id);
        userRepository.deleteById(id);
        return user;
    }

    // DELETE ALL
    public void deleteAllUsers() {
        userRepository.deleteAll();
    }

    // PUT
    public User updateUser(Long id, User user) {
        User existingUser = getUserById(id);

        // Check if email is already used by another user
        userRepository.findByEmail(user.getEmail())
                .ifPresent(u -> {
                    // Only throw exception if email belongs to a different user
                    if (!u.getId().equals(existingUser.getId())) {
                        throw new RuntimeException("Email ID already used: " + user.getEmail());
                    }
                });

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());

        return userRepository.save(existingUser);
    }

    // PATCH
    public User updateEmail(Long id, String email) {

        userRepository.findByEmail(email)
                .ifPresent(u -> {
                    throw new RuntimeException("Email already exists");
                });

        User user = getUserById(id);
        user.setEmail(email);
        return userRepository.save(user);
    }
}
