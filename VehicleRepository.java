package com.example.demo.repository;

import com.example.demo.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * VehicleRepository Interface
 * Extends JpaRepository to provide standard CRUD (Create, Read, Update, Delete)
 * functionality for the Vehicle entity.
 * * JpaRepository<[Entity Type], [ID Type]>
 */
@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
    
    // Spring Data JPA automatically provides methods like:
    // save(Vehicle vehicle)
    // findById(Integer id)
    // findAll()
    // delete(Vehicle vehicle)
    
}
