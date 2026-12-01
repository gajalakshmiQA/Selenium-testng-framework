# Selenium + Java + TestNG Automation Framework
![Extent Report](report.png)

Test automation framework for [SauceDemo](https://www.saucedemo.com) (a public practice e-commerce site).

## Tech stack
Java 11+ | Selenium 4 | TestNG | Maven | Page Object Model | Apache POI (Excel) | ExtentReports | GitHub Actions

## Features
- Page Object Model with a reusable `BasePage` (explicit waits)
- Data-driven tests: TestNG `@DataProvider` (login) and Excel (checkout)
- Thread-safe `DriverFactory` (Chrome/Firefox, headless option)
- Config via `config.properties`, overridable from the command line
- Extent HTML report with automatic screenshots on failure
- CI pipeline running tests in headless Chrome on every push

## Project structure
```
src/main/java/com/qa
  framework/  config, driver, listeners, reports, utils
  pages/      BasePage, LoginPage, InventoryPage, CartPage, CheckoutPage
src/test/java/com/qa/tests    BaseTest, LoginTests, InventoryTests, CheckoutTests
src/test/resources            config.properties, testdata/CheckoutData.xlsx
testng.xml                    suite definition
```

## Run
```
mvn clean test
mvn clean test -Dbrowser=firefox
mvn clean test -Dheadless=true
```
Report: `reports/ExtentReport.html`

## Test coverage
| Area | Scenarios |
|------|-----------|
| Login | valid, locked-out user, wrong password, empty username, empty password |
| Inventory | add one / many products, cart badge count, sort by price |
| Checkout | successful order and missing-field validations (Excel driven) |
