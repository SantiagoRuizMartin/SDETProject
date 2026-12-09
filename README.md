# Java SDET Practice

A browser automation practice project using Java, Cucumber, TestNG, and Selenium.

Requires JDK 25 to build and run.

## Failure screenshots

Failed UI tests save a screenshot before closing Chrome, in unique folders
under `target/screenshots/`. Cucumber also embeds the screenshot in
`target/cucumber-report.html`. TestNG logs the screenshot path in its output;
setup failures are captured too.

GitHub Actions includes these files in the `test-reports` artifact, even when
tests fail. Screenshot capture errors are logged and browser teardown still runs.
Successful tests do not generate screenshots. The original failure stack trace
remains in the test reports.

## Pull request checks

`.github/workflows/ci.yml` runs on pull requests, pushes to `main` or `master`,
and manually from GitHub's Actions tab. It has two independent checks:

- **Format and lint** validates Java formatting with Spotless and runs Checkstyle.
- **TestNG and Cucumber UI tests** runs the complete `mvn test` suite on Java 25
  in Chrome. Xvfb supplies a virtual display so the existing browser setup works.

Check and fix Java formatting locally:

```powershell
mvn spotless:check checkstyle:check
mvn spotless:apply
```

Spotless uses a pinned Palantir Java formatter; `apply` edits Java files and
`check` only validates. Run the check again after applying fixes.

After pushing this workflow, open a pull request to see the checks. Test reports
are available under **Actions → workflow run → Artifacts → test-reports**, including
on failures. External DemoQA availability can affect UI results.

To require green checks before merging, configure a branch ruleset in GitHub
**Settings → Rules → Rulesets** for your default branch. Require pull requests
and both status checks above (run the workflow once so they appear).

## Java lint

```powershell
mvn checkstyle:check
```

Checks all Java files under `src/main/java` and `src/test/java`, without
launching browsers or running tests. Rules are in `checkstyle.xml` and check
unused imports, wildcard imports, missing braces, empty statements, and class
and method names. Violations fail the command and include file and line details.
This command checks code; it does not automatically format or fix it.
It does not lint Gherkin feature files, XML, or Markdown.

Run all tests with `mvn test`, or only the Cucumber UI scenarios with:

Run both UI entry points:

```powershell
mvn test "-Dtest=DemoQaTextBoxTest,RunCucumberTest"
```


Cucumber scenarios live in `src/test/resources/features`, with Selenium step
definitions in `src/test/java/portfolio/steps/DemoQaTextBoxSteps.java`.
Chrome is required for the UI tests; Selenium Manager handles the driver.
The Cucumber HTML report is generated at `target/cucumber-report.html`.
