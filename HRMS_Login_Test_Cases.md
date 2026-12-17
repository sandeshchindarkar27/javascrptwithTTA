# HRMS Login Page - Test Case Document

| Field | Information |
|---|---|
| Project | HRMS Web Application |
| Module | Login |
| Prepared by | Automation Tester |
| Prepared date | 17-Dec-2026 |
| Test framework | Selenium 4, Java 17, TestNG, POM, Maven |
| Execution environment | Configured through `src/test/resources/config.properties` |
| Browser | Chrome (configurable to Edge or Firefox) |
| Defect severity | High for valid login failure; Medium for invalid login failure |

## Preconditions
1. The application URL is reachable.
2. A valid active HRMS account is available.
3. Chrome and browser-compatible driver setup are available.
4. Login page locators are configured in `config.properties`.
5. Test data in `src/test/resources/test-data.csv` is updated.

## Test Data

| Data ID | Scenario | Username | Password | Type |
|---|---|---|---|---|
| TD-LOGIN-001 | Valid login | `replace_with_valid_hrms_username` | `replace_with_valid_hrms_password` | Positive / valid |
| TD-LOGIN-002 | Invalid login | `invalid_user` | `Invalid@123` | Negative / invalid |

**Security note:** Replace sample credentials and do not commit real passwords to a public repository. Use a dedicated QA account and approved secret management.

## Test Cases

| TC ID | Test title | Priority | Precondition | Test steps | Test data | Expected result | Postcondition | Automation method |
|---|---|---|---|---|---|---|---|---|
| HRMS-LOGIN-TC-001 | Verify login with valid credentials | P1 / High | User is not logged in and login page is loaded | 1. Open login URL.<br>2. Enter valid username.<br>3. Enter valid password.<br>4. Click Login. | TD-LOGIN-001 | Login completes successfully; dashboard/home page is displayed; URL or dashboard indicator confirms authenticated state. | Session is established and browser closes after test teardown. | `validLoginShouldOpenDashboard()` |
| HRMS-LOGIN-TC-002 | Verify login with invalid credentials | P1 / High | User is not logged in and login page is loaded | 1. Open login URL.<br>2. Enter invalid username.<br>3. Enter invalid password.<br>4. Click Login. | TD-LOGIN-002 | Application remains on login page and displays a visible authentication error. | No authenticated session is created; browser closes after test teardown. | `invalidLoginShouldShowErrorMessage()` |

## Exit Criteria
- Both automated test cases execute.
- The valid credential test passes with an accessible QA account.
- The invalid credential test passes and an error message is visible.
- Extent report is generated.
- No hidden implicit waits are used.

## Automation Execution

```powershell
mvn clean test
```

Report: `reports/HRMS_Login_Automation_Report.html`  
Failure screenshots: `test-output/screenshots/`

## Locator Maintenance
Update login field, button and error/dashboard locators in `src/test/resources/config.properties` when the application UI changes. The framework is POM-based, so test logic remains independent from page locators.
