# DBMS_MiniProject
Vehicle Rental Management System (VRMS): A full-stack application for managing inventory, bookings, and financial processing. The backend is built with Java Spring Boot, providing a robust REST API. All data and complex business rules (Triggers/Stored Procedures) are enforced by MySQL, ensuring high transactional integrity.


# Vehicle Rental Management System

## Description

A full-stack vehicle rental management system built with Spring Boot backend and a responsive HTML/CSS/JavaScript frontend. The system allows users to manage vehicles, customers, and bookings with a clean, modern interface.

## Features

- Vehicle inventory management
- Customer registration and management
- Booking system with rental calculations
- Real-time availability status
- Responsive web interface

## Prerequisites

- Java 17 or higher
- Maven (or use the included Maven wrapper `mvnw`)
- MySQL Server 8.0 or higher

## Setup Instructions

### 1. Database Setup

1. Install and start MySQL Server on your system.
2. Open MySQL command line or a MySQL client (like MySQL Workbench).
3. Run the SQL script located at `database/schema.sql` to create the database, tables, and initial data.

The script will create:
- `vehicle_rental_management` database
- `vehicles`, `customers`, `bookings` tables
- Stored procedures and triggers for rental calculations

### 2. Backend Configuration

1. Navigate to the `backend/demo/` directory.
2. Open `src/main/resources/application.properties`.
3. Update the MySQL connection details if your credentials differ from the defaults:
   ```
   spring.datasource.url=jdbc:mysql://localhost:3306/vehicle_rental_management
   spring.datasource.username=root
   spring.datasource.password=12345
   ```

### 3. Frontend Setup

The frontend is a static HTML file located at `frontend/frontend/rental_app.html`. No additional setup is required.

## How to Run the Project

### Start the Backend Server

1. Open a terminal/command prompt.
2. Navigate to the `backend/demo/` directory:
   ```
   cd backend/demo
   ```
3. Run the Spring Boot application using Maven wrapper:
   - On Windows: `.\mvnw.cmd spring-boot:run`
   - On Linux/Mac: `./mvnw spring-boot:run`

The server will start on `http://localhost:8080`. You should see logs indicating successful startup and database connection.

### Access the Application

1. Open your web browser.
2. Navigate to the frontend by opening the file directly: `frontend/frontend/rental_app.html`
3. Alternatively, you can serve the HTML file through a local server if needed.

The frontend will communicate with the backend APIs running on `localhost:8080`.

## API Endpoints

The backend provides RESTful APIs:

- `GET /vehicles` - Retrieve all vehicles
- `POST /vehicles` - Add a new vehicle
- `GET /bookings` - Retrieve all bookings
- `POST /bookings` - Create a new booking
- `GET /customers` - Retrieve all customers
- `POST /customers` - Add a new customer

## Technologies Used

### Backend
- **Spring Boot 3.4.11** - Framework for building the REST API
- **Spring Data JPA** - Data access layer
- **Hibernate** - ORM for database operations
- **MySQL** - Database management system
- **Maven** - Build and dependency management

### Frontend
- **HTML5** - Structure
- **CSS3 with Tailwind CSS** - Styling and responsive design
- **JavaScript (ES6+)** - Client-side logic and API interactions
- **Google Fonts (Inter)** - Typography

## Project Structure

```
VehicleRentalProject/
├── backend/
│   └── demo/
│       ├── src/main/java/com/example/demo/
│       │   ├── model/          # JPA entities
│       │   ├── repository/     # Data repositories
│       │   └── service/        # Business logic
│       ├── src/main/resources/
│       │   ├── application.properties
│       │   └── schema.sql
│       └── pom.xml
├── frontend/
│   └── frontend/
│       └── rental_app.html
├── database/
│   └── schema.sql
└── README.md
```

## Troubleshooting

### Common Issues

1. **Port 8080 already in use**: Change the port in `application.properties` by setting `server.port=8081` or another available port.

2. **Database connection failed**: 
   - Ensure MySQL is running
   - Verify credentials in `application.properties`
   - Make sure the database `vehicle_rental_management` exists (run `schema.sql`)

3. **Java version mismatch**: Ensure you have Java 17 installed. Check with `java -version`.

4. **Maven not found**: Use the included Maven wrapper (`mvnw.cmd` on Windows, `mvnw` on Unix).

### Logs

Check the console output when starting the backend for detailed error messages and startup information.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is for educational purposes. Please check individual component licenses for commercial use.
