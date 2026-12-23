# Selenium Java Automation Framework

Automation framework built from scratch in Java to demonstrate end-to-end test automation with real Git Flow workflow (branch -> PR -> merge).

## Tech Stack

- Java 21
- Maven
- Selenium 4 - with Selenium Manager (no manual driver download)
- TestNG
- Cucumber (BDD)
- Allure Reports
- Page Object Model (POM)

## Architecture

- **DriverFactory with ThreadLocal:** Thread-safe driver management, ready for parallel execution
- **Page Object Model:** Locators and actions separated from tests
- **Configurable Execution:** Browser and headless mode controlled from `config.properties`
- **Hooks:** Setup / Teardown with TestNG and Cucumber
- **Reporting:** Allure + HTML report for TestNG and Cucumber
- **Logging:** Execution logs for debugging

## Key Features

- **Selenium Manager:** No need for `System.setProperty` or external WebDriverManager. Selenium 4 downloads the correct driver automatically.
- **Headless Execution:** Run with or without UI, configurable for local debugging or CI/CD.
    - `headless=true` -> runs without opening browser (CI / Jenkins)
    - `headless=false` -> runs with visible browser (local debugging)
- **Multi-Browser Support:** Chrome, Firefox, Edge

## Test Execution

```bash
mvn clean test
```

## Open Test Report

```bash
allure serve target/allure-results
```

## Status
In Progress - Actively maintained as portfolio project