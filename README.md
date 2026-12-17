# HRMS Login Automation Framework

## Technology
- Java 17
- Selenium 4
- TestNG
- Page Object Model
- Maven
- Extent Reports
- WebDriverManager

## Structure
- `src/main/java/com/hrms/framework` – configuration, waits, browser setup
- `src/main/java/com/hrms/pages` – page objects
- `src/test/java/com/hrms/tests` – TestNG tests and base setup
- `src/main/java/com/hrms/listeners` – Extent and screenshot listener
- `src/test/resources/test-data.csv` – valid and invalid credentials
- `src/test/resources/config.properties` – environment, browser, locators and wait timeout
- `testng.xml` – TestNG suite configuration
- `reports/` – HTML report
- `test-output/screenshots/` – failure screenshots

## Before execution
1. Open `src/test/resources/config.properties`.
2. Replace `base.url` with the actual HRMS login URL.
3. Replace the valid credentials in `test-data.csv` and/or `config.properties`.
4. Update locator values in `config.properties` if they differ from the application's HTML.
5. Ensure Chrome, Edge or Firefox is installed.

The valid credential in `test-data.csv` must belong to an active account. Never commit a real password to source control; for team use, pass credentials through JVM or environment variables:

```powershell
mvn test -Dbase.url="https://hrms.company.com/login" `
  -Dvalid.username="your_username" `
  -Dvalid.password="your_password"
```

Note: The CSV reader supplies test data, while JVM `-Dvalid.*` properties override config values only if the test reads ConfigReader. The delivered login tests currently read CSV values, so provide real credentials in `test-data.csv` or update the test to use `ConfigReader` keys.

## Run
```powershell
mvn clean test
```

Open `reports/HRMS_Login_Automation_Report.html` after execution.

## Waiting policy
No implicit waits are used. `WaitUtils` uses `WebDriverWait` with a configurable timeout for element visibility, clickability and URL conditions.
