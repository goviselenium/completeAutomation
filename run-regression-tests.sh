#!/bin/bash
# Script to run Regression Tests locally on Linux/Mac
# Author: Testers Talk

export TEST_EXECUTION_ENV="qa"

echo ""
echo "===================================================="
echo "Running Regression Tests"
echo "Environment: $TEST_EXECUTION_ENV"
echo "===================================================="
echo ""

# Run Maven regression tests
mvn clean test -Dgroups="RegressionTesting" -DTEST_EXECUTION_ENV=$TEST_EXECUTION_ENV

if [ $? -eq 0 ]; then
    echo ""
    echo "===================================================="
    echo "Regression tests completed successfully!"
    echo "===================================================="
else
    echo ""
    echo "===================================================="
    echo "Regression tests failed. Check the logs."
    echo "===================================================="
    exit 1
fi
