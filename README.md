# Java SDET Practice

A browser automation practice project using Java, Cucumber, TestNG, and Selenium.

Requires JDK 25 to build and run.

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
