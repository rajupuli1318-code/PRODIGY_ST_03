# Automated Login Test Cases

**Application:** https://www.saucedemo.com/

**Automation Tool:** Selenium WebDriver

**Programming Language:** Java

**Testing Framework:** TestNG

## Positive Testing

### TC_LOGIN_001 – Valid Login

- **Description:** Verify login using valid credentials.
- **Preconditions:** Login page should be opened.
- **Test Steps:**
  1. Enter username `standard_user`.
  2. Enter password `secret_sauce`.
  3. Click Login.
- **Expected Result:** User should successfully navigate to the Products page.

## Negative Testing

### TC_LOGIN_002 – Invalid Username

- **Description:** Verify login using an invalid username.
- **Preconditions:** Login page should be opened.
- **Test Steps:**
  1. Enter username `wrong_user`.
  2. Enter password `secret_sauce`.
  3. Click Login.
- **Expected Result:** Appropriate error message should be displayed.

### TC_LOGIN_003 – Invalid Password

- **Description:** Verify login using an invalid password.
- **Preconditions:** Login page should be opened.
- **Test Steps:**
  1. Enter username `standard_user`.
  2. Enter password `wrong_password`.
  3. Click Login.
- **Expected Result:** Appropriate error message should be displayed.

### TC_LOGIN_004 – Both Fields Empty

- **Description:** Verify login without entering username and password.
- **Preconditions:** Login page should be opened.
- **Test Steps:**
  1. Leave username empty.
  2. Leave password empty.
  3. Click Login.
- **Expected Result:** Username required error message should be displayed.

### TC_LOGIN_005 – Empty Username

- **Description:** Verify login with an empty username.
- **Preconditions:** Login page should be opened.
- **Test Steps:**
  1. Leave username empty.
  2. Enter password `secret_sauce`.
  3. Click Login.
- **Expected Result:** Username required error message should be displayed.

### TC_LOGIN_006 – Empty Password

- **Description:** Verify login with an empty password.
- **Preconditions:** Login page should be opened.
- **Test Steps:**
  1. Enter username `standard_user`.
  2. Leave password empty.
  3. Click Login.
- **Expected Result:** Password required error message should be displayed.

## Summary

Total Test Cases: 6

Positive Test Cases: 1

Negative Test Cases: 5
