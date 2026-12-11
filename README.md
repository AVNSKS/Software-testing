# Playwright Todo Automation Testing

## Objective

This beginner-friendly project automates common Todo list actions against the real, publicly accessible [Playwright TodoMVC demo](https://demo.playwright.dev/todomvc/). The Playwright documentation site itself is documentation, so this project uses its TodoMVC demo as the application under test.

## Technology

- **Java 17+**: language for the tests.
- **Playwright for Java**: opens and drives a Chromium browser with auto-waiting locators.
- **Maven**: downloads dependencies, compiles, and runs the project.
- **TestNG**: organizes test cases and provides assertions and HTML results.

## Requirements and installation

Install Java 17 or newer and Maven. From this project folder, install the Playwright browser binaries once:

```bash
mvn -q -DskipTests compile
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```

The project currently launches Chromium in headless mode. Internet access is required to reach the demo site.

## Run tests

```bash
mvn test
```

The HTML report is written to `reports/testng/index.html` (with supporting TestNG report files alongside it). Maven Surefire also stores machine-readable results in `target/surefire-reports/`. Failure screenshots, if any, are saved to `reports/screenshots/`.

## Project layout

- `pom.xml`: Java dependencies and Maven build / TestNG report configuration.
- `testng.xml`: TestNG suite that selects `TodoTests`.
- `src/test/java/base/BaseTest.java`: starts a fresh Playwright Chromium context before each test, opens the app, and closes resources afterward.
- `src/test/java/pages/TodoPage.java`: Page Object containing verified app locators and Todo actions.
- `src/test/java/tests/TodoTests.java`: independent scenarios and assertions.
- `src/test/java/utils/ScreenshotUtil.java`: saves a full-page PNG after a failed test.
- `reports/`: generated HTML results and failure screenshots.

## Test cases

1. `homepageLoads`: verifies the TodoMVC heading appears.
2. `addOneTodo`: adds one task.
3. `addMultipleTodos`: adds two distinct tasks.
4. `completeTodo`: checks a task and verifies its completed state.
5. `editTodo`: changes a task title using the app's double-click editing interaction.
6. `deleteTodo`: removes a task.
7. `emptySubmissionDoesNotCreateTask`: verifies Enter on an empty input creates no item.
8. `taskPersistsAfterRefresh`: verifies the demo retains a task after reloading. Each test starts with cleared storage, so tests do not depend on one another.

## Notes for beginners

`BaseTest` owns browser lifecycle, `TodoPage` describes actions on the page, and `TodoTests` describes expected behavior. Prefer role, placeholder, and scoped locators; Playwright waits for elements to become ready, so the tests do not use fixed sleeps.

## CI/CD with GitHub Actions

This project uses GitHub Actions instead of Jenkins so the CI workflow is stored with the code, runs automatically on GitHub events, and does not require a separately managed Jenkins server.

### What the workflow runs

`.github/workflows/automation-tests.yml` runs on every push, pull request, or manual `workflow_dispatch`. It sets up Temurin Java 17 (matching `pom.xml`), installs Chromium and its Linux dependencies using the Playwright Java CLI, and runs `mvn --batch-mode test`. Tests run headlessly as configured in `BaseTest`.

The current checkout contains the Java Playwright/TestNG Todo suite only. It does not contain Selenium tests, Cypress package/spec files, JMeter `.jmx` plans, or an Extent Reports dependency. The workflow therefore runs the real Maven suite and publishes its TestNG reports; it does not claim to execute those absent suites or generate Extent Reports. Those existing deliverables must be added to this checkout before their real execution commands can be included without inventing test cases or results.

### Triggering and reading a run

- Push a commit or open/update a pull request to start the workflow automatically.
- To start one manually, open the repository's **Actions** tab, choose **Automation Tests**, then select **Run workflow**.
- A successful Maven suite produces the TestNG HTML report at `reports/testng/index.html`. Maven Surefire also writes machine-readable results to `target/surefire-reports/`.
- On a failed test, `BaseTest` saves a screenshot under `reports/screenshots/`. The workflow also saves the complete Maven console output to `reports/execution.log`.
- Open the completed workflow run and download **automation-test-evidence** from **Artifacts**. The artifact upload uses `if: always()`, so it runs after test failures too. Artifacts are retained for 14 days.

### Interpreting the result

The Maven step fails the workflow when a test fails; log capture preserves that exit status. Artifact upload still runs, so you can inspect the HTML report, XML results, screenshots, and execution log. A green workflow means the configured Playwright/TestNG suite passed; it does not indicate that the missing Selenium, Cypress, JMeter, or Extent Reports deliverables ran.
