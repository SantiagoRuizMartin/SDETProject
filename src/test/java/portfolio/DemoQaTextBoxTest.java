package portfolio;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import portfolio.pages.DemoQaTextBoxPage;
import portfolio.support.FailureDiagnostics;

public class DemoQaTextBoxTest {
    private WebDriver driver;
    private DemoQaTextBoxPage textBoxPage;

    @BeforeMethod
    public void openForm() {
        driver = new ChromeDriver();
        try {
            driver.manage().window().setSize(new Dimension(1440, 1000));
            textBoxPage = new DemoQaTextBoxPage(driver);
            textBoxPage.open();
        } catch (RuntimeException exception) {
            FailureDiagnostics.capture(driver, "DemoQaTextBoxTest-setup", null);
            throw exception;
        }
    }

    @Test
    public void displaysSubmittedNameAndEmail() {
        String name = "Santiago Ruiz";
        String email = "santiago@example.com";

        textBoxPage.enterNameAndEmail(name, email);
        textBoxPage.submit();

        Assert.assertEquals(textBoxPage.getSubmittedName(), "Name:" + name);
        Assert.assertEquals(textBoxPage.getSubmittedEmail(), "Email:" + email);
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        if (driver != null) {
            try {
                if (result.getStatus() == ITestResult.FAILURE) {
                    FailureDiagnostics.capture(driver, result.getName(), null);
                }
            } finally {
                driver.quit();
            }
        }
    }
}
