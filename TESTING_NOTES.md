# Testing Notes

## Project Overview

This project automates the login functionality of the SauceDemo web application using Selenium WebDriver, Java, TestNG, and Maven.

## Tools Used

- **Java:** Programming language used to write automation scripts.
- **Selenium WebDriver:** Used to automate browser interactions.
- **TestNG:** Used to organize and execute test cases.
- **Maven:** Used to manage project dependencies and execute tests.
- **Eclipse IDE:** Used for writing and maintaining Java code.
- **Google Chrome:** Browser used for automation testing.

## Automation Approach

1. Open the SauceDemo login page.
2. Enter username and password.
3. Click the Login button.
4. Verify successful login or error messages.
5. Execute each test independently using TestNG.
6. Close the browser after each test.

## Test Coverage

- Valid login credentials.
- Invalid username.
- Invalid password.
- Both login fields empty.
- Empty username.
- Empty password.

## Important Observations

- Selenium successfully launched and controlled Chrome.
- Explicit waits were used to wait for page navigation and error messages.
- A 2-second pause was added after important browser actions to make execution easier to observe.
- TestNG successfully discovered and executed all six test methods.
- All six test cases passed during the recorded execution.

## Conclusion

The automation suite successfully tested the positive and negative login scenarios. All recorded tests passed without failures or errors.
