#!/bin/bash

# Build and Run Script for Postal Code Service

echo "================================================"
echo "Building Postal Code Service"
echo "================================================"

# Clean and build the project
mvn clean package -DskipTests

if [ $? -eq 0 ]; then
    echo "================================================"
    echo "Build successful! Starting the service..."
    echo "================================================"
    
    # Run the service
    mvn spring-boot:run
else
    echo "================================================"
    echo "Build failed! Please check the errors above."
    echo "================================================"
    exit 1
fi
