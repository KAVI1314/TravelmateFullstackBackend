package com.example.TravelMate.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TravelMate.entity.Route;
import com.example.TravelMate.exception.RouteNotFoundException;
import com.example.TravelMate.repository.RouteRepository;

@Service
public class RouteService {

    @Autowired
    private RouteRepository routeRepository;

    public List<Route> listRoutes() {
        return routeRepository.findAll();
    }

    public Route plotRoute(Route route) {
        return routeRepository.save(route);
    }

    public Route findRoute(Long id) {
        return routeRepository.findById(id)
                .orElseThrow(() -> new RouteNotFoundException("Route not found"));
    }

    public Route reroute(Long id, Route details) {
        Route existing = routeRepository.findById(id)
                .orElseThrow(() -> new RouteNotFoundException("Route not found"));

        existing.setRouteName(details.getRouteName());
        existing.setOrigin(details.getOrigin());
        existing.setDestination(details.getDestination());
        existing.setDistanceKm(details.getDistanceKm());
        existing.setEstimatedDuration(details.getEstimatedDuration());
        existing.setTransportMode(details.getTransportMode());
        existing.setEstimatedFare(details.getEstimatedFare());
        existing.setRouteDescription(details.getRouteDescription());

        return routeRepository.save(existing);
    }

    public void removeRoute(Long id) {
        Route route = routeRepository.findById(id)
                .orElseThrow(() -> new RouteNotFoundException("Route not found"));
        routeRepository.delete(route);
    }
}