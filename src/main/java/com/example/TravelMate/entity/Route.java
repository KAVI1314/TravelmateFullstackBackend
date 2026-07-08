package com.example.TravelMate.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "routes")
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "routeName should not be empty")
    @Size(min = 3, max = 50, message = "routeName should be between 3 to 50 characters")
    @jakarta.persistence.Column(length = 255)
    private String routeName;

    @NotBlank(message = "origin should not be empty")
    private String origin;

    @NotBlank(message = "destination should not be empty")
    private String destination;

    @Min(value = 1, message = "distanceKm should be at least 1")
    private double distanceKm;

    @NotBlank(message = "estimatedDuration should not be empty")
    private String estimatedDuration;

    @NotBlank(message = "transportMode should not be empty")
    private String transportMode;

    @Min(value = 1, message = "estimatedFare should be at least 1")
    private double estimatedFare;

    @NotBlank(message = "routeDescription should not be empty")
    private String routeDescription;

    public Route() {
    }

    public Route(String routeName, String origin, String destination,
            double distanceKm, String estimatedDuration,
            String transportMode, double estimatedFare,
            String routeDescription) {
        this.routeName = routeName;
        this.origin = origin;
        this.destination = destination;
        this.distanceKm = distanceKm;
        this.estimatedDuration = estimatedDuration;
        this.transportMode = transportMode;
        this.estimatedFare = estimatedFare;
        this.routeDescription = routeDescription;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRouteName() {
        return routeName;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public String getEstimatedDuration() {
        return estimatedDuration;
    }

    public void setEstimatedDuration(String estimatedDuration) {
        this.estimatedDuration = estimatedDuration;
    }

    public String getTransportMode() {
        return transportMode;
    }

    public void setTransportMode(String transportMode) {
        this.transportMode = transportMode;
    }

    public double getEstimatedFare() {
        return estimatedFare;
    }

    public void setEstimatedFare(double estimatedFare) {
        this.estimatedFare = estimatedFare;
    }

    public String getRouteDescription() {
        return routeDescription;
    }

    public void setRouteDescription(String routeDescription) {
        this.routeDescription = routeDescription;
    }

}
