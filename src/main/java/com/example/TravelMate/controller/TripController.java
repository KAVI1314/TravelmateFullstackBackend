package com.example.TravelMate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.example.TravelMate.entity.Trip;
import com.example.TravelMate.service.TripService;

@RestController
@RequestMapping("/trips")
public class TripController {

    @Autowired
    private TripService tripService;

    @GetMapping
    public List<Trip> listTrips() {
        return tripService.listTrips();
    }

    @GetMapping("/{id}")
    public Trip findTrip(@PathVariable Long id) {
        return tripService.findTrip(id);
    }

    @PostMapping
    public Trip planTrip(@Valid @RequestBody Trip trip) {
        return tripService.planTrip(trip);
    }

    @PutMapping("/{id}")
    public Trip rescheduleTrip(@PathVariable Long id,
            @Valid @RequestBody Trip trip) {
        return tripService.rescheduleTrip(id, trip);
    }

    @DeleteMapping("/{id}")
    public String cancelTrip(@PathVariable Long id) {
        tripService.cancelTrip(id);
        return "Trip deleted successfully";
    }

    @GetMapping("/crsf")
    public CsrfToken crsf(CsrfToken token) {
        return token;
    }
}