# Java SDET Practice

A browser automation practice project using Java, Cucumber, TestNG, and Selenium.

Requires JDK 25 to build and run.

## API tests
```powershell
mvn test "-Dtest=DemoQaApiTest"
```

## Failure screenshots

Failed UI tests save a screenshot before closing Chrome, in unique folders
under `target/screenshots/`. Cucumber also embeds the screenshot in
`target/cucumber-report.html`. TestNG logs the screenshot path in its output;
setup failures are captured too.

## Pull request checks

`.github/workflows/ci.yml` runs on pull requests, pushes to `main` or `master`,
and manually from GitHub's Actions tab. It has two independent checks:

- **Format and lint** validates Java formatting with Spotless and runs Checkstyle.
- **TestNG, Cucumber UI and API tests** runs the default `mvn test` suite on Java 25
  in Chrome. Xvfb supplies a virtual display so the existing browser setup works.

Check and fix Java formatting locally:

```powershell
mvn spotless:check checkstyle:check
mvn spotless:apply
```

Spotless uses a pinned Palantir Java formatter; `apply` edits Java files and
`check` only validates. Run the check again after applying fixes.

## Java lint

```powershell
mvn checkstyle:check
```

Checks all Java files under `src/main/java` and `src/test/java`, without
launching browsers or running tests. Rules are in `checkstyle.xml` and check
unused imports, wildcard imports, missing braces, empty statements, and class
and method names. 

Run all tests with `mvn test`, or only the Cucumber UI scenarios with:

Run both UI entry points:

```powershell
mvn test "-Dtest=DemoQaTextBoxTest,RunCucumberTest"
```
