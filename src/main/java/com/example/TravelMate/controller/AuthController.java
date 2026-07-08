package com.example.TravelMate.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TravelMate.entity.SystemUser;
import com.example.TravelMate.service.AuthService;
import com.example.TravelMate.service.JwtService;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final AuthService authService;

    public AuthController(JwtService jwtService,AuthenticationManager authenticationManager,AuthService authService){
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.authService = authService;
    }

    @PostMapping("/register")
    public SystemUser register(@RequestBody SystemUser user) {
        return authService.register(user);   
    }    

    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody SystemUser user) {
      try {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getEmail(),
                        user.getPassword()
                ));

        String token = jwtService.generateToken(user.getEmail());
        SystemUser dbUser = authService.findByEmail(user.getEmail());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login Successful");
        response.put("token", token);
        if (dbUser != null) {
            if (dbUser.getRole() != null) {
                response.put("role", dbUser.getRole().name());
            }
            response.put("username", dbUser.getName());
            response.put("email", dbUser.getEmail());
        }

        return ResponseEntity.ok(response);

    } catch (BadCredentialsException e) {

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Invalid Email or Password");

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(response);
    }
}
   
}
