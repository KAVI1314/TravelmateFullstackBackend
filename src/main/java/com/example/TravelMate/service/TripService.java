package com.example.TravelMate.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TravelMate.entity.Trip;
import com.example.TravelMate.exception.TripNotFoundException;
import com.example.TravelMate.repository.TripRepository;

@Service
public class TripService {

    @Autowired
    private TripRepository tripRepository;

    public List<Trip> listTrips() {
        return tripRepository.findAll();
    }

    public Trip planTrip(Trip trip) {
        return tripRepository.save(trip);
    }

    public Trip findTrip(Long id) {

        return tripRepository.findById(id)
                .orElseThrow(() -> new TripNotFoundException(
                        "Trip not found"));
    }

    public Trip rescheduleTrip(Long id,
            Trip tripDetails) {

        Trip existingTrip = tripRepository.findById(id)
                .orElseThrow(() -> new TripNotFoundException(
                        "Trip not found"));

        existingTrip.setTitle(tripDetails.getTitle());
        existingTrip.setDestination(tripDetails.getDestination());
        existingTrip.setStartDate(tripDetails.getStartDate());
        existingTrip.setEndDate(tripDetails.getEndDate());
        existingTrip.setBudget(tripDetails.getBudget());
        existingTrip.setDescription(tripDetails.getDescription());

        return tripRepository.save(existingTrip);
    }

    public void cancelTrip(Long id) {

        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new TripNotFoundException(
                        "Trip not found"));

        tripRepository.delete(trip);
    }
}