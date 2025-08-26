#!/bin/bash

echo "==================================================="
echo "MakeMyTrip Mobile UI Automation Test Execution"
echo "==================================================="
echo 

echo "Checking for Maven installation..."
if ! command -v mvn &> /dev/null; then
    echo "Maven is not installed or not in PATH. Please install Maven and try again."
    exit 1
fi

echo "Maven found. Starting test execution..."
echo 

CURRENT_DIR=$(pwd)
echo "Current directory: $CURRENT_DIR"
echo 

echo "Running tests with TestNG XML configuration..."
mvn clean test -f makemytrip-mobile-automation/pom.xml

echo 
if [ $? -eq 0 ]; then
    echo "==================================================="
    echo "Test execution completed successfully!"
    echo "==================================================="
else
    echo "==================================================="
    echo "Test execution completed with errors."
    echo "Please check the logs for details."
    echo "==================================================="
fi

echo 
echo "Press Enter to exit..."
read