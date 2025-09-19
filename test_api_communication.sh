#!/bin/bash

echo "=== Testing Microservices REST API Communication ==="
echo

# Wait for services to be ready
echo "Make sure all services are running:"
echo "- UserService on port 9003"
echo "- MovieService on port 9004" 
echo "- TicketBookingService on port 9002"
echo

read -p "Press Enter to continue with testing..."

echo "1. Testing UserService endpoints..."
curl -X GET http://localhost:9003/users/allusers
echo -e "\n"

echo "2. Testing MovieService endpoints..."
curl -X GET http://localhost:9004/movies/all
echo -e "\n"

echo "3. Testing TicketBookingService endpoints..."
curl -X GET http://localhost:9002/bookings/all
echo -e "\n"

echo "4. Testing inter-service communication - User getting movies..."
curl -X GET http://localhost:9003/users/movies
echo -e "\n"

echo "5. Testing booking validation (will validate against user and movie services)..."
curl -X POST http://localhost:9002/bookings/validate \
  -H "Content-Type: application/json" \
  -d '{
    "bookingId": "B001",
    "userId": "U001", 
    "movieId": "M001",
    "bookingDate": "2024-01-15T10:30:00",
    "seats": 2,
    "status": "CONFIRMED"
  }'
echo -e "\n"

echo "=== Testing Complete ==="
echo "Check the responses above to verify inter-service communication is working."
