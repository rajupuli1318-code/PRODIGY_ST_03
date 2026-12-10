# Automated Login Test for a Web Application

## Project Overview
This project focuses on automating the login functionality of a web application using Selenium WebDriver, Java, TestNG, and Maven.

The testing is performed on the SauceDemo website.

**Application URL:** https://www.saucedemo.com/

## Objectives
- Automate the login functionality.
- Verify successful login with valid credentials.
- Verify error handling with invalid credentials.
- Test login functionality with empty fields.
- Execute automated test cases using TestNG.

## Tools and Technologies
- Java
- Selenium WebDriver
- TestNG
- Maven
- Eclipse IDE
- Google Chrome

## Test Scenarios
1. Valid username and password.
2. Invalid username.
3. Invalid password.
4. Both username and password empty.
5. Empty username.
6. Empty password.

## Test Execution Summary
- Total Test Cases: 6
- Passed: 6
- Failed: 0
- Skipped: 0
- Execution Status: BUILD SUCCESS

## Project Structure
```text
LoginAutomation/
├── pom.xml
├── src/
│   └── test/
│       └── java/
│           └── com/
│               └── prodigy/
│                   └── tests/
│                       └── LoginTest.java
└── target/
    └── surefire-reports/
```

## Conclusion
All six automated login test cases executed successfully. The application behaved as expected for the tested positive and negative login scenarios.
