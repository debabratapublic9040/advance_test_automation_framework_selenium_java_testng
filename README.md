# Advance Test Automation Framework

A Java-based UI test automation framework built with Selenium WebDriver, TestNG and Maven, using the Page Object Model. It supports data-driven testing (CSV, JSON, Excel), local, headless and LambdaTest cloud execution, Log4j2 logging and Extent HTML reports.

The application under test is the [OrangeHRM demo site](https://opensource-demo.orangehrmlive.com/web/index.php/auth/login).

## Contents

- [Tech stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Project structure](#project-structure)
- [Setup](#setup)
- [Configuration](#configuration)
- [Running tests](#running-tests)
- [Test cases](#test-cases)
- [Framework design](#framework-design)
- [Test data](#test-data)
- [Reports, logs and screenshots](#reports-logs-and-screenshots)
- [Adding a new test](#adding-a-new-test)

## Tech stack

| Tool | Version | Purpose |
|------|---------|---------|
| Selenium Java | 4.34.0 | Browser automation |
| TestNG | 7.11.0 | Test runner, data providers, listeners, retries |
| Maven Surefire | 3.5.2 | Runs the TestNG suite |
| Gson | 2.14.0 | Reads JSON config and data |
| OpenCSV | 5.12.0 | Reads CSV data |
| Apache POI / POI OOXML | 5.5.1 | Reads Excel data |
| Log4j2 | 2.26.1 | Logging |
| Extent Reports | 5.1.2 | HTML reporting |

## Prerequisites

- JDK 11 or later (required by Selenium and TestNG)
- Maven 3.x
- Chrome, Firefox, Edge or Safari (Safari on macOS only)
- Eclipse with the TestNG and Maven plugins (optional)
- A LambdaTest account (only for cloud execution)

Browser drivers are resolved automatically by Selenium Manager.

## Project structure

```
advance_test_automation_framework_selenium_java_testng/
├── config/
│   ├── config.json              # URL, user and retry count per environment
│   └── QA/DEV/UAT/PROD.config   # Properties files (only QA is filled in)
├── src/test/java/
│   ├── constants/               # Browser and Env enums
│   ├── data_providers/          # TestNG data providers
│   ├── listeners/               # Test listener and retry analyzer
│   ├── pages/                   # Page objects
│   ├── Pojo/                    # Data classes for config and users
│   ├── tests/                   # Test classes and Test_Base
│   └── utility/                 # Browser, readers, reporting, logging, LambdaTest
├── src/test/resources/
│   └── log4j2.xml               # Logging configuration
├── test_data/                   # login_data.csv / .json / .xlsx
├── logs/                        # Generated
├── reports/                     # Generated
├── screenshots/                 # Generated
├── pom.xml
└── testng.xml
```

## Setup

1. Get the project onto your machine.
2. In Eclipse: **File → Import → Maven → Existing Maven Projects**.
3. Download dependencies and compile:

```bash
mvn clean test-compile
```

## Configuration

### `config/config.json`

Each environment (`DEV`, `QA`, `UAT`, `PROD`) has these keys:

```json
{
  "environment": {
    "QA": {
      "url": "<application URL>",
      "user_name": "<username>",
      "password": "<password>",
      "MAX_NUM_OF_ATTEMPTS": 2
    }
  }
}
```

The framework currently always reads the `QA` block. It uses `url` and `MAX_NUM_OF_ATTEMPTS` (the number of retries for a failed test).

### `config/<ENV>.config`

Properties files read by `Properties_Reader`. Keys are looked up in upper case:

```properties
APP_URL = <application URL>
MAX_NUM_OF_ATTEMPTS = 2
USERNAME = <username>
PASSWORD = <password>
```

The valid login test reads `USERNAME` and `PASSWORD` from `QA.config`.

### Runtime parameters

| Parameter | Values | Default in `Test_Base` |
|-----------|--------|------------------------|
| `browser` | `chrome`, `firefox`, `edge`, `safari` | `chrome` |
| `is_headless` | `true`, `false` | `true` |
| `is_lambda_Test` | `true`, `false` | `false` |

## Running tests

### Maven

Pass all three parameters:

```bash
mvn clean test -Dbrowser=chrome -Dis_headless=false -Dis_lambda_Test=false
```

In PowerShell, quote each one, for example `"-Dbrowser=chrome"`.

`testng.xml` runs the `Login Tests` group with methods in parallel on 4 threads.

### Eclipse

Right-click a test class and choose **Run As → TestNG Test**.

### LambdaTest

Set your LambdaTest credentials in `utility/Lambda_Test_Utility.java`, then run:

```bash
mvn clean test -Dbrowser=chrome -Dis_headless=false -Dis_lambda_Test=true
```

Sessions run on Windows 10 with the latest browser version, under the build name `Selenium 4`.

## Test cases

| Class | What it does | How to run |
|-------|--------------|------------|
| `Test01_Valid_Login_Test` | Logs in with the QA credentials. Groups: `e2e`, `sanity`, `smoke`, `regression` | In `testng.xml` |
| `Test02_Invalid_Login_Test` | Checks the `Invalid credentials` message | Java application (`main`) |
| `Test03_Dashboard_Text_Validation_In_Dashboard_Page` | Logs in and checks the `Dashboard` heading | Java application (`main`) |
| `Test04_Login_Data_Driven_Test` | Logs in once for each row of Excel data | TestNG, not in `testng.xml` |

## Framework design

**Page Object Model**
- `Browser_Utility`: abstract base class that holds a `ThreadLocal<WebDriver>` and common actions (open URL, click, type, clear, get text, explicit waits of 10 seconds, screenshot).
- `Login_Page`: login locators, valid login (returns `Dashboard_Page`) and invalid login validation.
- `Dashboard_Page`: validates the dashboard heading.

**Test base**
`Test_Base` starts a local or LambdaTest browser before each test method and quits it afterwards.

**Listener and retry**
- `Test_Listener` logs test events, writes the Extent report and captures a screenshot on failure.
- `My_Retry_Analyzer` reruns a failed test up to `MAX_NUM_OF_ATTEMPTS` times.

## Test data

| File | Format | Data provider name |
|------|--------|--------------------|
| `login_data.json` | `{"data": [{"user_name": "...", "password": "..."}]}` | `login_test_data_driven_test_json_data_provider` |
| `login_data.csv` | Header `user_name,password` | `login_test_data_driven_test_csv_data_provider` |
| `login_data.xlsx` | Sheet `login_data` with a header row | `login_test_data_driven_test_excel_data_provider` |

To change the data source, change `dataProvider` in `Test04_Login_Data_Driven_Test`.

## Reports, logs and screenshots

| Output | Location |
|--------|----------|
| Extent HTML report | `reports/automation_report_<yyyyMMdd_HHmmss>.html` |
| Log file | `logs/automation_log_<date_time>.log` |
| Failure screenshots | `screenshots/<test_name>_<yyyyMMdd_HHmmss>.png` |

## Adding a new test

1. Add or extend a page object in `pages/` that extends `Browser_Utility`.
2. Create a test class in `tests/` that extends `Test_Base`.
3. Add `@Listeners(listeners.Test_Listener.class)` and `@Test` methods.
4. Add the class to `testng.xml`.

```java
@Listeners(listeners.Test_Listener.class)
public class Test05_Example_Test extends Test_Base {

    @Test(description = "Example test", groups = { "smoke" })
    public void example_test() {
        loginPage.do_login_with_valid_credential("<username>", "<password>")
                 .validate_dashboard_text("Dashboard");
    }
}
```
