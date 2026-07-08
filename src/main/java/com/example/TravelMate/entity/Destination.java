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
@Table(name = "destinations")
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "name should not be empty")
    @Size(min = 3, max = 50, message = "name should be between 3 to 50 characters")
    @jakarta.persistence.Column(length = 255)
    private String name;

    @NotBlank(message = "city should not be empty")
    private String city;

    @NotBlank(message = "state should not be empty")
    private String state;

    @NotBlank(message = "country should not be empty")
    private String country;

    @NotBlank(message = "description should not be empty")
    private String description;

    @Min(value = 1, message = "averageCost should be at least 1")
    private double averageCost;

    @NotBlank(message = "bestSeason should not be empty")
    private String bestSeason;

    public Destination() {
    }

    public Destination(String name, String city, String state,
            String country, String description,
            double averageCost, String bestSeason) {
        this.name = name;
        this.city = city;
        this.state = state;
        this.country = country;
        this.description = description;
        this.averageCost = averageCost;
        this.bestSeason = bestSeason;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAverageCost() {
        return averageCost;
    }

    public void setAverageCost(double averageCost) {
        this.averageCost = averageCost;
    }

    public String getBestSeason() {
        return bestSeason;
    }

    public void setBestSeason(String bestSeason) {
        this.bestSeason = bestSeason;
    }

}