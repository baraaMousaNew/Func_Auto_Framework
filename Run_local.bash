#!/bin/bash

# Run your tests
mvn clean test

# Generate allure report in target/site/allure-maven-plugin
mvn allure:report