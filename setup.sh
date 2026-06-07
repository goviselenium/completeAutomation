#!/bin/bash
# Script to setup project for development on Linux/Mac
# Author: Testers Talk

echo ""
echo "===================================================="
echo "Setting up Java/Selenium/TestNG Project"
echo "===================================================="
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "Maven is not installed. Please install Maven first."
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Java is not installed. Please install Java 11 or higher."
    exit 1
fi

# Download dependencies
echo "Downloading Maven dependencies..."
mvn clean install -DskipTests

# Make scripts executable
chmod +x run-all-tests.sh
chmod +x run-smoke-tests.sh
chmod +x run-regression-tests.sh

echo ""
echo "===================================================="
echo "Setup completed successfully!"
echo "===================================================="
echo ""
echo "To run tests, use one of the following commands:"
echo "  ./run-all-tests.sh        # Run all tests"
echo "  ./run-smoke-tests.sh      # Run smoke tests"
echo "  ./run-regression-tests.sh # Run regression tests"
echo ""
