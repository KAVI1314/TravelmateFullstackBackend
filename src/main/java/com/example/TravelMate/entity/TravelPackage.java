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
@Table(name = "travel_packages")
public class TravelPackage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "packageName should not be empty")
    @Size(min = 3, max = 50, message = "packageName should be between 3 to 50 characters")
    @jakarta.persistence.Column(length = 255)
    private String packageName;

    @NotBlank(message = "description should not be empty")
    private String description;

    @Min(value = 1, message = "durationDays should be at least 1")
    private int durationDays;

    @Min(value = 1, message = "price should be at least 1")
    private double price;

    @Min(value = 1, message = "maxGroupSize should be at least 1")
    private int maxGroupSize;

    @NotBlank(message = "packageType should not be empty")
    private String packageType;

    private boolean available;

    public TravelPackage() {
    }

    public TravelPackage(String packageName, String description, int durationDays,
            double price, int maxGroupSize, String packageType,
            boolean available) {
        this.packageName = packageName;
        this.description = description;
        this.durationDays = durationDays;
        this.price = price;
        this.maxGroupSize = maxGroupSize;
        this.packageType = packageType;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getMaxGroupSize() {
        return maxGroupSize;
    }

    public void setMaxGroupSize(int maxGroupSize) {
        this.maxGroupSize = maxGroupSize;
    }

    public String getPackageType() {
        return packageType;
    }

    public void setPackageType(String packageType) {
        this.packageType = packageType;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

}
