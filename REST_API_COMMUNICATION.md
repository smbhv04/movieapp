# Microservices REST API Communication Setup

This document explains the REST API communication setup between the three microservices: UserService, MovieService, and TicketBookingService.

## Service Configuration

### Port Configuration
- **UserService**: `http://localhost:9003`
- **MovieService**: `http://localhost:9004`
- **TicketBookingService**: `http://localhost:9002`

### Dependencies Added
- `spring-boot-starter-webflux` - Added to all services for WebClient support
- WebClient configuration beans created in each service

## Inter-Service Communication Architecture

### 1. TicketBookingService → UserService & MovieService
**Purpose**: Validates users and movies before creating bookings

**Client Services**:
- `UserServiceClient`: Validates user existence
- `MovieServiceClient`: Validates movie existence

**Enhanced Endpoints**:
- `POST /bookings/add` - Now validates user and movie via REST calls
- `GET /bookings/{bookingId}/details` - Returns booking with user and movie details
- `POST /bookings/validate` - Validates booking data against other services

### 2. UserService → MovieService & TicketBookingService
**Purpose**: Provides user dashboard with movie and booking information

**Client Services**:
- `MovieServiceClient`: Fetches movie information
- `BookingServiceClient`: Fetches user bookings

**Enhanced Endpoints**:
- `GET /users/{userId}/bookings` - Returns user's bookings via REST API
- `GET /users/movies` - Returns all movies via REST API
- `GET /users/movies/{movieId}` - Returns specific movie via REST API

### 3. MovieService → TicketBookingService
**Purpose**: Provides movie analytics and booking statistics

**Client Services**:
- `BookingServiceClient`: Fetches movie-related bookings

**Enhanced Endpoints**:
- `GET /movies/{movieId}/bookings` - Returns all bookings for a movie
- `GET /movies/{movieId}/stats` - Returns movie with booking statistics

## Key Features Implemented

### 1. Data Validation
- BookingService validates user and movie existence before creating bookings
- Prevents orphaned bookings with invalid references

### 2. Comprehensive Data Retrieval
- Services can fetch related data from other services
- Rich response objects with combined data from multiple services

### 3. Error Handling
- WebClient calls wrapped in try-catch blocks
- Graceful degradation when services are unavailable

### 4. Configuration Management
- Service URLs configured in application.properties
- Easy to modify for different environments

## API Examples

### Creating a Booking (with validation)
```bash
POST http://localhost:9002/bookings/add
{
    "bookingId": "B001",
    "userId": "U001",
    "movieId": "M001",
    "bookingDate": "2024-01-15T10:30:00",
    "seats": 2,
    "status": "CONFIRMED"
}
```
*This will validate that user U001 and movie M001 exist before creating the booking*

### Getting Booking Details
```bash
GET http://localhost:9002/bookings/B001/details
```
*Returns booking with complete user and movie information*

### Getting User's Bookings via UserService
```bash
GET http://localhost:9003/users/U001/bookings
```
*UserService calls BookingService to get user's bookings*

### Getting Movie Statistics
```bash
GET http://localhost:9004/movies/M001/stats
```
*Returns movie info with total bookings and seats booked*

## Service Dependencies

### TicketBookingService depends on:
- UserService (for user validation)
- MovieService (for movie validation)

### UserService depends on:
- MovieService (for movie information)
- TicketBookingService (for booking information)

### MovieService depends on:
- TicketBookingService (for booking statistics)

## Testing the Setup

1. **Start all services**:
   ```bash
   # Terminal 1 - UserService
   cd userService && mvn spring-boot:run
   
   # Terminal 2 - MovieService  
   cd MovieService && mvn spring-boot:run
   
   # Terminal 3 - TicketBookingService
   cd TicketBookingService && mvn spring-boot:run
   ```

2. **Test inter-service communication**:
   - Add a user via UserService
   - Add a movie via MovieService
   - Create a booking via TicketBookingService (will validate user and movie)
   - Get booking details (will fetch user and movie info)

## Benefits of This Architecture

1. **Loose Coupling**: Services communicate via well-defined REST APIs
2. **Scalability**: Each service can be scaled independently
3. **Resilience**: Services can handle failures of dependent services
4. **Data Consistency**: Validation ensures referential integrity across services
5. **Rich APIs**: Combined data from multiple services in single requests

## Future Enhancements

1. **Circuit Breaker Pattern**: Add resilience for service failures
2. **Caching**: Cache frequently accessed data from other services
3. **Async Communication**: Use message queues for non-critical operations
4. **Service Discovery**: Use service registry for dynamic service location
5. **API Gateway**: Centralize routing and cross-cutting concerns
