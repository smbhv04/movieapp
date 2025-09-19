#!/bin/bash

echo "=== Stopping All Microservices ==="
echo

# Function to stop a service
stop_service() {
    local service_name=$1
    
    if [ -f "logs/${service_name}.pid" ]; then
        local pid=$(cat "logs/${service_name}.pid")
        echo "Stopping $service_name (PID: $pid)..."
        kill $pid 2>/dev/null
        rm "logs/${service_name}.pid"
        echo "$service_name stopped"
    else
        echo "$service_name PID file not found"
    fi
}

stop_service "userService"
stop_service "MovieService"
stop_service "TicketBookingService"

echo
echo "All services stopped."
echo "Log files are preserved in the 'logs' directory."
