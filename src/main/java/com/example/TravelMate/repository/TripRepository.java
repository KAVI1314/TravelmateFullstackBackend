package com.example.TravelMate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.TravelMate.entity.Trip;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
}