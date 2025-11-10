/*
    Vehicle Rental Management System - Backend Logic Blueprint
    
    This Java file outlines the structure (Models, Services, Controllers) 
    for a backend application (e.g., Spring Boot) that would connect the 
    HTML frontend to the MySQL database. This code is a blueprint and is 
    not runnable on its own.

    CURRENCY NOTE: All monetary values (dailyRate, baseCharge, lateFee, totalCost) 
    are assumed to be in Indian Rupees (₹ / INR).
*/

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.sql.Types;

// --- 1. Model (Entity) - Represents the 'vehicles' table ---
// In a real application, this class would have JPA annotations (@Entity, @Table)
public class Vehicle {
    private Integer vehicleId;
    private String make;
    private String model;
    private Double dailyRate; // Daily rate in Indian Rupees (₹)
    private String status; // E.g., "available", "rented"
    
    // Getters and Setters would be implemented here
}

// Model for Booking
public class Booking {
    private Integer bookingId;
    private Integer vehicleId;
    private Integer customerId;
    private LocalDate rentalStartDate;
    private LocalDate rentalEndDate;
    private String status; // E.g., "active", "completed"
    private Double dailyRateAtBooking; // Rate locked at booking time (₹)
    
    // Getters and Setters
}

// Model for the calculated charges receipt (all amounts in ₹)
public class RentalReceipt {
    private BigDecimal baseCharge;
    private BigDecimal lateFee;
    private BigDecimal totalCost;
    
    // Getters and Setters
}


// --- 2. Repository - Handles database queries (Simulated interfaces) ---
/*
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
    List<Vehicle> findByStatus(String status);
}

public interface BookingRepository extends JpaRepository<Booking, Integer> {
    List<Booking> findByStatus(String status);
}
*/

// --- 3. Service - Contains the core business logic ---
// @Service
public class RentalService {

    // Dependencies (Repositories, JdbcTemplate) would be injected here

    /**
     * Creates a new booking. The associated DB trigger will update the vehicle status.
     */
    public Booking createBooking(Booking newBooking) {
        // Implementation logic: Validate dates, check vehicle availability, save the booking entity
        // return bookingRepo.save(newBooking);
        System.out.println("Creating new booking in the database...");
        return null; // Placeholder for actual return value
    }
    
    /**
     * Handles the vehicle return process by executing the stored procedure to 
     * calculate final charges (in ₹) and update the vehicle status.
     */
    public RentalReceipt returnVehicle(Integer bookingId) {
        // Implementation logic to call the sp_CalculateRentalCharges procedure
        
        /*
        // Example using JdbcTemplate to call the procedure:
        SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("sp_CalculateRentalCharges")
                .declareParameters(
                    new SqlParameter("p_booking_id", Types.INTEGER),
                    new SqlParameter("p_actual_return_date", Types.DATE)
                );
        
        Map<String, Object> inParams = new HashMap<>();
        inParams.put("p_booking_id", bookingId);
        inParams.put("p_actual_return_date", java.sql.Date.valueOf(LocalDate.now()));
        
        // Execute the call, which calculates charges and updates vehicle status via trigger
        Map<String, Object> result = simpleJdbcCall.execute(inParams);
        */
        
        System.out.println("Calling stored procedure to calculate charges and finalize booking...");
        
        // Logic to map database results (INR) to a receipt object
        // RentalReceipt receipt = new RentalReceipt();
        // receipt.setBaseCharge((BigDecimal) result.get("baseCharge"));
        // receipt.setLateFee((BigDecimal) result.get("lateFee"));
        // receipt.setTotalCost((BigDecimal) result.get("totalCost"));
        
        // return receipt;
        return new RentalReceipt(); // Placeholder
    }
    
    public List<Vehicle> getAvailableVehicles() {
        // return vehicleRepo.findByStatus("available");
        return null; // Placeholder
    }
    
    public List<Booking> getActiveBookings() {
        // return bookingRepo.findByStatus("active");
        return null; // Placeholder
    }
}


// --- 4. Controller - Exposes REST APIs for the frontend ---
// @RestController
// @RequestMapping("/api")
public class RentalController {

    // @Autowired
    // private RentalService rentalService;

    // @GetMapping("/vehicles/available")
    public List<Vehicle> getAvailableVehicles() {
        // return rentalService.getAvailableVehicles();
        return null;
    }

    // @PostMapping("/bookings")
    public Booking createBooking(/*@RequestBody*/ Booking booking) {
        // return rentalService.createBooking(booking);
        return null;
    }

    // @PostMapping("/bookings/{id}/return")
    public RentalReceipt returnVehicle(/*@PathVariable*/ Integer id) {
        // This endpoint calls the service layer to handle the return and calculate final charges in ₹
        // return rentalService.returnVehicle(id);
        return null;
    }
}

//netstat -ano | findstr :8080             in case u face error with busy port
//taskkill /PID <THE_PID_NUMBER> /F            ex- taskkill /PID 12345 /F
    //.\mvnw.cmd spring-boot:run