# Java SDET Practice

A browser automation practice project using Java, Cucumber, TestNG, and Selenium.

Requires JDK 25 to build and run.

Run all tests with `mvn test`, or only the Cucumber UI scenarios with:

```powershell
mvn test "-Dtest=RunCucumberTest"
```

Cucumber scenarios live in `src/test/resources/features`, with Selenium step
definitions in `src/test/java/portfolio/steps/DemoQaTextBoxSteps.java`.
Chrome is required for the UI tests; Selenium Manager handles the driver.
The Cucumber HTML report is generated at `target/cucumber-report.html`.
