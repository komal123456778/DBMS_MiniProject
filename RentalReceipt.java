package com.example.demo.model;

/**
 * RentalReceipt Model (DTO - Data Transfer Object)
 * Used to structure and return the final calculated charges and details to the client.
 * Does NOT map to a database table, so it does not use @Entity.
 */
public class RentalReceipt {

    private Integer bookingId;
    private Double dailyRate;
    private Integer rentalDays;
    private Double baseCharge;
    private Double lateFeeMultiplier; // 1.5x in this project
    private Double finalCharge;

    // Default Constructor
    public RentalReceipt() {
    }

    // Constructor used for returning final data
    public RentalReceipt(Integer bookingId, Double dailyRate, Integer rentalDays, Double baseCharge, Double lateFeeMultiplier, Double finalCharge) {
        this.bookingId = bookingId;
        this.dailyRate = dailyRate;
        this.rentalDays = rentalDays;
        this.baseCharge = baseCharge;
        this.lateFeeMultiplier = lateFeeMultiplier;
        this.finalCharge = finalCharge;
    }

    // --- Getters and Setters ---

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public Double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(Double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public Integer getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(Integer rentalDays) {
        this.rentalDays = rentalDays;
    }

    public Double getBaseCharge() {
        return baseCharge;
    }

    public void setBaseCharge(Double baseCharge) {
        this.baseCharge = baseCharge;
    }

    public Double getLateFeeMultiplier() {
        return lateFeeMultiplier;
    }

    public void setLateFeeMultiplier(Double lateFeeMultiplier) {
        this.lateFeeMultiplier = lateFeeMultiplier;
    }

    public Double getFinalCharge() {
        return finalCharge;
    }

    public void setFinalCharge(Double finalCharge) {
        this.finalCharge = finalCharge;
    }
}
