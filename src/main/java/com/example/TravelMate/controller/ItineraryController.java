package com.example.TravelMate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.example.TravelMate.entity.Itinerary;
import com.example.TravelMate.service.ItineraryService;

@RestController
@RequestMapping("/itineraries")
public class ItineraryController {

    @Autowired
    private ItineraryService itineraryService;

    @GetMapping
    public List<Itinerary> listItineraries() {
        return itineraryService.listItineraries();
    }

    @GetMapping("/{id}")
    public Itinerary findItinerary(@PathVariable Long id) {
        return itineraryService.findItinerary(id);
    }

    @PostMapping
    public Itinerary draftItinerary(@Valid @RequestBody Itinerary itinerary) {
        return itineraryService.draftItinerary(itinerary);
    }

    @PutMapping("/{id}")
    public Itinerary editItinerary(@PathVariable Long id,
            @Valid @RequestBody Itinerary itinerary) {
        return itineraryService.editItinerary(id, itinerary);
    }

    @DeleteMapping("/{id}")
    public String discardItinerary(@PathVariable Long id) {
        itineraryService.discardItinerary(id);
        return "Itinerary deleted successfully";
    }

    @GetMapping("/crsf")
    public CsrfToken crsf(CsrfToken token) {
        return token;
    }
}
