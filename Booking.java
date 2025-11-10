package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.util.Date;

/**
 * Booking Model (Entity)
 * Represents the 'bookings' table in the database.
 * This entity is managed by Spring Data JPA.
 */
@Entity
@Table(name = "bookings")
public class Booking {
    
    // Primary Key definition
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookingId;
    
    private Integer vehicleId; // Foreign key referencing Vehicle
    private Date startDate;
    private Date endDate;
    private Double totalCharge; // Calculated after rental is complete

    // Default Constructor (Required by JPA)
    public Booking() {
    }

    // Constructor for creating new booking objects
    public Booking(Integer vehicleId, Date startDate, Date endDate, Double totalCharge) {
        this.vehicleId = vehicleId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalCharge = totalCharge;
    }

    // --- Getters and Setters ---

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public Integer getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Integer vehicleId) {
        this.vehicleId = vehicleId;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Double getTotalCharge() {
        return totalCharge;
    }

    public void setTotalCharge(Double totalCharge) {
        this.totalCharge = totalCharge;
    }
}
