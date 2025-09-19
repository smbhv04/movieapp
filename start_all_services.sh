#!/bin/bash

echo "=== Starting All Microservices ==="
echo

# Function to start a service in background
start_service() {
    local service_name=$1
    local port=$2
    
    echo "Starting $service_name on port $port..."
    cd "$service_name"
    mvn spring-boot:run > "../logs/${service_name}.log" 2>&1 &
    echo "PID: $!" > "../logs/${service_name}.pid"
    cd ..
    echo "$service_name started in background"
}

# Create logs directory
mkdir -p logs

echo "Starting services..."
start_service "userService" "9003"
sleep 5
start_service "MovieService" "9004" 
sleep 5
start_service "TicketBookingService" "9002"

echo
echo "All services are starting up..."
echo "Check logs in the 'logs' directory:"
echo "- userService.log"
echo "- MovieService.log" 
echo "- TicketBookingService.log"
echo
echo "Services should be available at:"
echo "- UserService: http://localhost:9003"
echo "- MovieService: http://localhost:9004"
echo "- TicketBookingService: http://localhost:9002"
echo
echo "To stop all services, run: ./stop_all_services.sh"
echo "To test the API communication, run: ./test_api_communication.sh"
