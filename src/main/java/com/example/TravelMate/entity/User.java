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
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(value = 3, message = "traveler ID should be at least 3 digits")
    private int travelerId;

    @NotBlank(message = "username should not be empty")
    @Size(min = 3, max = 50, message = "username should be between 3 to 50 characters")
    @jakarta.persistence.Column(length = 255)
    private String username;

    @NotBlank(message = "password should not be empty")
    private String password;

    @NotBlank(message = "fullName should not be empty")
    private String fullName;

    @NotBlank(message = "email should not be empty")
    private String email;

    @NotBlank(message = "phone should not be empty")
    private String phone;

    @NotBlank(message = "role should not be empty")
    private String role;

    public User() {
    }

    public User(int travelerId, String username, String password,
            String fullName, String email,
            String phone, String role) {

        this.travelerId = travelerId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.role = role;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getTravelerId() {
        return travelerId;
    }

    public void setTravelerId(int travelerId) {
        this.travelerId = travelerId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}