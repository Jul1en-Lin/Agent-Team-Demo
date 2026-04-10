#!/bin/bash

set -e

echo "=== Quality Gate Verification ==="

# Backend tests
echo "Running backend tests..."
cd backend
./mvnw test -q

# Check coverage
COVERAGE=$(cat target/site/jacoco/index.html | grep -o "Total[^%]*%" | head -1 | grep -o "[0-9]*")
if [ "$COVERAGE" -lt 80 ]; then
    echo "ERROR: Test coverage $COVERAGE% is below 80%"
    exit 1
fi
echo "Backend coverage: $COVERAGE%"

cd ..

# Frontend tests
echo "Running frontend tests..."
cd frontend
npm run test -- --run

echo "=== All Quality Gates Passed ==="
