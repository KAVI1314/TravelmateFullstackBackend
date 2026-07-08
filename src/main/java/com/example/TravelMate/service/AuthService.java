package com.example.TravelMate.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.TravelMate.entity.SystemUser;
import com.example.TravelMate.repository.SystemUserRepo;

@Service
public class AuthService {

    private final PasswordEncoder encoder;
    private final SystemUserRepo userRepo;    

    public AuthService(PasswordEncoder encoder, SystemUserRepo userRepo) {
        this.encoder = encoder;
        this.userRepo = userRepo;
    }

    public SystemUser register(SystemUser user) {
       user.setPassword(encoder.encode(user.getPassword()));
       return userRepo.save(user);
    }
    public boolean verifyPassword(String email, String password) {

    SystemUser user = userRepo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    // System.out.println("Entered Password : " + password);
    // System.out.println("Stored Password  : " + user.getPassword());

    boolean result = encoder.matches(password, user.getPassword());

    System.out.println("Password Match : " + result);

    return result;
}


    public SystemUser findByEmail(String email) {
        return userRepo.findByEmail(email).orElse(null);
    }
}
