#!/bin/bash
# Script to run Smoke Tests locally on Linux/Mac
# Author: Testers Talk

export TEST_EXECUTION_ENV="qa"

echo ""
echo "===================================================="
echo "Running Smoke Tests"
echo "Environment: $TEST_EXECUTION_ENV"
echo "===================================================="
echo ""

# Run Maven smoke tests
mvn clean test -Dgroups="SmokeTesting" -DTEST_EXECUTION_ENV=$TEST_EXECUTION_ENV

if [ $? -eq 0 ]; then
    echo ""
    echo "===================================================="
    echo "Smoke tests completed successfully!"
    echo "===================================================="
else
    echo ""
    echo "===================================================="
    echo "Smoke tests failed. Check the logs."
    echo "===================================================="
    exit 1
fi
