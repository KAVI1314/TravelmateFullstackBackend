package com.example.TravelMate.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.TravelMate.entity.User;
import com.example.TravelMate.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    // Get all users
    public List<User> browseUsers() {
        return userRepository.findAll();
    }

    // Create user
    public User registerUser(User data) {
        String bcryPass = passwordEncoder.encode(data.getPassword());
        data.setPassword(bcryPass);
        return userRepository.save(data);
    }

    public User findUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }

    public User modifyUser(Long id, User data) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        existingUser.setTravelerId(data.getTravelerId());
        existingUser.setUsername(data.getUsername());
        existingUser.setFullName(data.getFullName());
        existingUser.setEmail(data.getEmail());
        existingUser.setPhone(data.getPhone());
        existingUser.setRole(data.getRole());

        if (data.getPassword() != null && !data.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(data.getPassword()));
        }

        return userRepository.save(existingUser);
    }

    public User removeUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
        userRepository.delete(user);
        return user;
    }

    public String generateToken(String email) {
        return jwtService.generateToken(email);
    }
}