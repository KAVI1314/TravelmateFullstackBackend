package com.example.TravelMate.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TravelMate.exception.ItineraryNotFoundException;
import com.example.TravelMate.entity.Itinerary;
import com.example.TravelMate.repository.ItineraryRepository;

@Service
public class ItineraryService {

    @Autowired
    private ItineraryRepository itineraryRepository;

    public List<Itinerary> listItineraries() {
        return itineraryRepository.findAll();
    }

    public Itinerary draftItinerary(Itinerary itinerary) {
        return itineraryRepository.save(itinerary);
    }

    public Itinerary findItinerary(Long id) {
        return itineraryRepository.findById(id)
                .orElseThrow(() -> new ItineraryNotFoundException("Itinerary not found"));
    }

    public Itinerary editItinerary(Long id, Itinerary details) {
        Itinerary existing = itineraryRepository.findById(id)
                .orElseThrow(() -> new ItineraryNotFoundException("Itinerary not found"));

        existing.setTitle(details.getTitle());
        existing.setDestination(details.getDestination());
        existing.setStartDate(details.getStartDate());
        existing.setEndDate(details.getEndDate());
        existing.setTotalDays(details.getTotalDays());
        existing.setActivities(details.getActivities());
        existing.setAccommodation(details.getAccommodation());
        existing.setTransportMode(details.getTransportMode());

        return itineraryRepository.save(existing);
    }

    public void discardItinerary(Long id) {
        Itinerary itinerary = itineraryRepository.findById(id)
                .orElseThrow(() -> new ItineraryNotFoundException("Itinerary not found"));
        itineraryRepository.delete(itinerary);
    }
}
