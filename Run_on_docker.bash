#!/bin/bash

# Start Docker environment
docker-compose up -d

sleep 10

# Run your tests
mvn clean test

# Generate allure report in target/site/allure-maven-plugin
mvn allure:report

#mvn allure:serve

# Optional: tear down after tests complete
docker-compose down