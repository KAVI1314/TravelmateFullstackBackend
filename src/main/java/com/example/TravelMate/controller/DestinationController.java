package com.example.TravelMate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.example.TravelMate.entity.Destination;
import com.example.TravelMate.service.DestinationService;

@RestController
@RequestMapping("/destinations")
public class DestinationController {

    @Autowired
    private DestinationService destinationService;

  
    @GetMapping
    public List<Destination> exploreDestinations() {
        return destinationService.exploreDestinations();
    }

    @GetMapping("/{id}")
    public Destination findDestination(@PathVariable Long id) {
        return destinationService.findDestination(id);
    }

    @PostMapping
    public Destination registerDestination(@Valid @RequestBody Destination destination) {
        return destinationService.registerDestination(destination);
    }

  
    @PutMapping("/{id}")
    public Destination modifyDestination(@PathVariable Long id,
            @Valid @RequestBody Destination destination) {
        return destinationService.modifyDestination(id, destination);
    }

    @DeleteMapping("/{id}")
    public String removeDestination(@PathVariable Long id) {
        destinationService.removeDestination(id);
        return "Destination deleted successfully";
    }

    @GetMapping("/crsf")
    public CsrfToken crsf(CsrfToken token) {
        return token;
    }
}