# AeroSense Monitoring & Fleet Assignments API

# Developer

- **Name**: [Your Name]
- **Code**: u20231e795

## What is this?

This is a REST API for managing flight records and drones in the AeroSense ecosystem. It allows you to create flight records and retrieve drone information through simple HTTP requests.

## What can it do?

- **Create Flight Records**: Add new flight records to the system with drone information, flight status, altitudes, battery level, and flight state.
- **Get All Drones**: Retrieve all drones registered in the system.

## Key Features

- **Flight Record Registration**: Register flight records with complete information including drone serial number, operation status, altitudes, battery level, and flight state.
- **Drone Management**: Manage drone information including serial number, customer ID, and preferred altitude.
- **Business Rules**: The system ensures data integrity by validating drone serial numbers, altitude ranges, battery levels, and ensuring drones exist before creating flight records.
- **Automatic ID Generation**: Each flight record and drone gets a unique identifier automatically generated when created.
- **Audit Trail**: The system tracks when records are created and last updated.
- **Event-Driven Updates**: When a flight record is created, the system automatically updates the drone's preferred altitude if the target altitude differs.

## How to use it?

- **Create Flight Record**: Send a POST request to `/api/v1/flight-records` with flight record information in JSON format.
- **Get All Drones**: Send a GET request to `/api/v1/drones` to retrieve all drones.

## Technical Details

- Built with Spring Boot 3.5.7
- Uses MySQL database (aerosense schema) for data storage
- Follows Domain-Driven Design (DDD) architecture with bounded contexts (tracking and assignments)
- Includes comprehensive error handling with internationalization (i18n)
- API documentation available via Swagger/OpenAPI
- Implements CQRS pattern for command and query separation
- Uses Anti-Corruption Layer (ACL) for communication between bounded contexts
- Event-driven architecture for cross-bounded context updates

## What information is required?

When creating a flight record, you need to provide:
- Drone serial number (format: DRN-XXXX-YY)
- Operation status (IDLE or IN_FLIGHT)
- Target altitude (between 50.0 and 500.0 meters)
- Current altitude (positive value in meters)
- Battery level (between 0.0 and 100.0)
- Flight state (ASCENDING, CRUISING, or DESCENDING)
- Recorded at timestamp (format: yyyy-MM-dd HH:mm:ss, cannot be in the future)

The system will automatically generate a unique ID for each new flight record and validate that the drone exists before creating the record.

## Initial Data

The system automatically populates the database with initial drone data when the application starts:
- DRN-AX23-FL (Customer ID: 3, Preferred Altitude: 120.0)
- DRN-BQ11-RS (Customer ID: 5, Preferred Altitude: 200.0)
- DRN-CM77-ZP (Customer ID: 2, Preferred Altitude: 150.0)
- DRN-DX90-TQ (Customer ID: 1, Preferred Altitude: 180.0)
