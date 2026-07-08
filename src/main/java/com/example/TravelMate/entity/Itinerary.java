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
@Table(name = "itineraries")
public class Itinerary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "title should not be empty")
    @Size(min = 3, max = 50, message = "title should be between 3 to 50 characters")
    @jakarta.persistence.Column(length = 255)
    private String title;

    @NotBlank(message = "destination should not be empty")
    private String destination;

    @NotBlank(message = "startDate should not be empty")
    private String startDate;

    @NotBlank(message = "endDate should not be empty")
    private String endDate;

    @Min(value = 1, message = "totalDays should be at least 1")
    private int totalDays;

    @NotBlank(message = "activities should not be empty")
    private String activities;

    @NotBlank(message = "accommodation should not be empty")
    private String accommodation;

    @NotBlank(message = "transportMode should not be empty")
    private String transportMode;

    public Itinerary() {
    }

    public Itinerary(String title, String destination, String startDate,
            String endDate, int totalDays, String activities,
            String accommodation, String transportMode) {
        this.title = title;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalDays = totalDays;
        this.activities = activities;
        this.accommodation = accommodation;
        this.transportMode = transportMode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public int getTotalDays() {
        return totalDays;
    }

    public void setTotalDays(int totalDays) {
        this.totalDays = totalDays;
    }

    public String getActivities() {
        return activities;
    }

    public void setActivities(String activities) {
        this.activities = activities;
    }

    public String getAccommodation() {
        return accommodation;
    }

    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation;
    }

    public String getTransportMode() {
        return transportMode;
    }

    public void setTransportMode(String transportMode) {
        this.transportMode = transportMode;
    }

}
