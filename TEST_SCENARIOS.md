# Login Testing Scenarios

**Application:** https://www.saucedemo.com/

**Testing Type:** Automation Testing

**Tool:** Selenium WebDriver with Java and TestNG

## Positive Testing

| Scenario ID | Test Scenario | Expected Result |
|---|---|---|
| TS_001 | Login with valid username and password | User should successfully navigate to the Products page. |

## Negative Testing

| Scenario ID | Test Scenario | Expected Result |
|---|---|---|
| TS_002 | Login with invalid username | Appropriate error message should be displayed. |
| TS_003 | Login with invalid password | Appropriate error message should be displayed. |
| TS_004 | Login with both fields empty | Username required error message should be displayed. |
| TS_005 | Login with empty username | Username required error message should be displayed. |
| TS_006 | Login with empty password | Password required error message should be displayed. |

## Conclusion

A total of six login testing scenarios were identified, covering both positive and negative testing.
