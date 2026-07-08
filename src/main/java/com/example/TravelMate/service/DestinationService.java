package com.example.TravelMate.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TravelMate.entity.Destination;
import com.example.TravelMate.exception.DestinationNotFoundException;
import com.example.TravelMate.repository.DestinationRepository;

@Service
public class DestinationService {

    @Autowired
    private DestinationRepository destinationRepository;

    public List<Destination> exploreDestinations() {
        return destinationRepository.findAll();
    }

    public Destination registerDestination(Destination destination) {
        return destinationRepository.save(destination);
    }

    public Destination findDestination(Long id) {

        return destinationRepository.findById(id)
                .orElseThrow(() -> new DestinationNotFoundException(
                        "Destination not found"));
    }

    public Destination modifyDestination(Long id,
            Destination details) {

        Destination existing = destinationRepository.findById(id)
                .orElseThrow(() -> new DestinationNotFoundException(
                        "Destination not found"));

        existing.setName(details.getName());
        existing.setCity(details.getCity());
        existing.setState(details.getState());
        existing.setCountry(details.getCountry());
        existing.setDescription(details.getDescription());
        existing.setAverageCost(details.getAverageCost());
        existing.setBestSeason(details.getBestSeason());

        return destinationRepository.save(existing);
    }

    public void removeDestination(Long id) {

        Destination destination = destinationRepository.findById(id)
                .orElseThrow(() -> new DestinationNotFoundException(
                        "Destination not found"));

        destinationRepository.delete(destination);
    }
}