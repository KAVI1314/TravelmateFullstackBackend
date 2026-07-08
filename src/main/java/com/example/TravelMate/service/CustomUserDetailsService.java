package com.example.TravelMate.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.TravelMate.entity.SystemUser;
import com.example.TravelMate.repository.SystemUserRepo;

@Service
public class CustomUserDetailsService implements UserDetailsService {

  @Autowired
  private SystemUserRepo userRepo;

  @Override
  public UserDetails loadUserByUsername(String email)
      throws UsernameNotFoundException {

    SystemUser user = userRepo.findByEmail(email)
        .orElseThrow(() -> new UsernameNotFoundException(
            "User not found"));

    return User.builder()
        .username(user.getEmail())
        .password(user.getPassword())
        .roles(user.getRole().name())
        .build();
  }
}
