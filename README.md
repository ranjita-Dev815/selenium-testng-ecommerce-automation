# AutomationExercise UI automation

Needs JDK 17+, Maven and Google Chrome. Selenium downloads the driver itself.

    mvn test                    # visible browser
    mvn test -Dheadless=true    # headless

Reports: `target/surefire-reports/index.html`
Failure screenshots: `target/screenshots/`

- `base/` driver setup, config, screenshots
- `pages/` page objects (locators and actions)
- `tests/` test cases and assertions

For a real application, do not commit real credentials. Pass them from CI secrets.
## Test results

9/9 test cases passed.

![Test results](screenshot/testcase_screenshot.jpeg)
