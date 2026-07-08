package com.example.TravelMate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.TravelMate.entity.User;
import com.example.TravelMate.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> browseUsers() {
        return userService.browseUsers();
    }

    @GetMapping("/{id}")
    public User findUser(@PathVariable Long id) {
        return userService.findUser(id);
    }

    @PostMapping
    public User registerUser(@Valid @RequestBody User user) {
        return userService.registerUser(user);
    }

    @PutMapping("/{id}")
    public User modifyUser(@PathVariable Long id,
            @Valid @RequestBody User user) {
        return userService.modifyUser(id, user);
    }

    @DeleteMapping("/{id}")
    public User removeUser(@PathVariable Long id) {
        return userService.removeUser(id);
    }

    @PostMapping("/generate-token")
    public String generateToken(@RequestParam("email") String email) {
        return userService.generateToken(email);
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}