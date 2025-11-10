package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

// We are assuming Lombok is NOT used, so full getters/setters/constructors are included.

/**
 * Represents the 'vehicles' table in the database.
 * This entity is managed by Spring Data JPA.
 */
@Entity
@Table(name = "vehicles")
public class Vehicle {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer vehicleId;
    
    private String make;
    private String model;
    private Double dailyRate; // Daily rate in Indian Rupees (₹)
    private String status; // E.g., "available", "rented", "maintenance"

    // Default Constructor (Required by JPA)
    public Vehicle() {
    }

    // Constructor for creating new vehicle objects
    public Vehicle(String make, String model, Double dailyRate, String status) {
        this.make = make;
        this.model = model;
        this.dailyRate = dailyRate;
        this.status = status;
    }

    // --- Getters and Setters ---

    public Integer getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Integer vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(Double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
