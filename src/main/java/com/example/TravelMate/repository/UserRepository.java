package com.example.TravelMate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.TravelMate.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}