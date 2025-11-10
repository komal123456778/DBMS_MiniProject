package com.example.demo.repository;

import com.example.demo.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * BookingRepository Interface
 * Extends JpaRepository to provide standard CRUD functionality for the Booking entity.
 * It uses the Booking Model and its primary key type (Integer).
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {
    
    // Custom query methods can be added here if needed, 
    // but standard CRUD methods are inherited from JpaRepository.
    
}
