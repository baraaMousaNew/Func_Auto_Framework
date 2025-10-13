# IDEFramework

A comprehensive test automation framework built with Java, supporting both Selenium WebDriver and Playwright for web testing, with integrated API testing capabilities.

## Prerequisites

- **Java**: JDK 18 or higher
- **Maven**: 3.6+
- **Git**: For version control

## Run Tests

1. Command to run test cases:
```bash
# Run your tests
mvn clean test
```
2. Command to generate allure report:
```bash
# Generate allure report in target/site/allure-maven-plugin
mvn allure:report
```

Note: You can run them directly from the bash file **Run_local.bash**
Note: Test report is generated under **target/site/allure-maven-plugin/index.html**

## Configuration of Test Language
Test language configuration is made on test case level. Each test case has it's own set of test data (Arabic OR English).