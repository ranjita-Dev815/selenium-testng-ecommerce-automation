# E-commerce UI Test Automation

Automated UI tests for [Automation Exercise](https://automationexercise.com), a practice e-commerce website, built with Selenium WebDriver and TestNG using the Page Object Model.

## Tech stack

| Tool | Purpose |
|---|---|
| Java 17+ | Programming language |
| Selenium WebDriver 4.35.0 | Browser automation |
| TestNG 7.11.0 | Test execution and assertions |
| Maven | Build and dependencies |
| GitHub Actions | Continuous integration |

## Test coverage (9 tests)

| Module | Test case | What it checks |
|---|---|---|
| Account | `registerLogoutLoginDelete` | Register, logout, login and delete account |
| Account | `invalidLogin` | Error message for wrong credentials |
| Product | `search` | Product search shows results |
| Product | `categoryAndBrandFilter` | Category and brand pages |
| Product | `submitReview` | Product review submission |
| Cart | `addCheckQuantityAndRemove` | Cart quantity and item removal |
| Checkout | `placeOrder` | Order placement with dummy payment data |
| Forms | `contactUs` | Contact form submission |
| Forms | `subscribe` | Email subscription |

## Project structure

```
src/test/java/com/qa/
  base/    driver setup, config, screenshot listener
  pages/   page objects
  tests/   test classes
src/test/resources/config.properties
testng.xml
```

## How to run

Requires JDK 17+, Maven and Google Chrome.

```bash
git clone https://github.com/ranjita-Dev815/selenium-testng-ecommerce-automation.git
cd selenium-testng-ecommerce-automation
mvn test                    # visible browser
mvn test -Dheadless=true    # headless
```

In IntelliJ IDEA, you can also right-click `testng.xml` and select **Run**.

## Reports

- HTML report (Maven run): `target/surefire-reports/index.html`
- Failure screenshots: `target/screenshots/`

## Test results

All 9 test cases passed in a local run.

![Test results](screenshot/testcase_screenshot.jpeg)

## Project walkthrough

Here is the overall walkthrough of the project: [Video](https://drive.google.com/file/d/1CFvZb-I1652GNIQ5j_9oAr4B_sqzowUn/view?usp=sharing)

## Reports

[Allure report (PDF)](https://drive.google.com/file/d/1Sp5dls1pw7o5wTEvlkqOw4ga9idNX1gR/view?usp=sharing)

## Author

Ranjita Kumari

