#!/bin/bash
# Script to run all tests locally on Linux/Mac
# Author: Testers Talk

export TEST_EXECUTION_ENV="qa"

echo ""
echo "===================================================="
echo "Running All Selenium TestNG Tests"
echo "Environment: $TEST_EXECUTION_ENV"
echo "===================================================="
echo ""

# Run Maven tests
mvn clean test -Dgroups="" -DTEST_EXECUTION_ENV=$TEST_EXECUTION_ENV

if [ $? -eq 0 ]; then
    echo ""
    echo "===================================================="
    echo "All tests completed successfully!"
    echo "===================================================="
else
    echo ""
    echo "===================================================="
    echo "Some tests failed. Check the logs."
    echo "===================================================="
    exit 1
fi
