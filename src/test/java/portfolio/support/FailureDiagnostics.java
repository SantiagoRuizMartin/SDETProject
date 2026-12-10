package portfolio.support;

import io.cucumber.java.Scenario;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

public final class FailureDiagnostics {
    private FailureDiagnostics() {}

    public static void capture(WebDriver driver, String name, Scenario scenario) {
        if (driver == null) {
            return;
        }
        Path directory =
                Path.of("target", "screenshots", name.replaceAll("[^a-zA-Z0-9_-]", "_") + "-" + UUID.randomUUID());
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.createDirectories(directory);
            Files.write(directory.resolve("screenshot.png"), screenshot);
            Reporter.log(
                    "Failure screenshot: " + directory.resolve("screenshot.png").toAbsolutePath(), true);
            if (scenario != null) {
                scenario.attach(screenshot, "image/png", "Failure screenshot");
            }
        } catch (IOException | RuntimeException exception) {
            Reporter.log("Could not capture failure screenshot: " + exception, true);
        }
    }
}
