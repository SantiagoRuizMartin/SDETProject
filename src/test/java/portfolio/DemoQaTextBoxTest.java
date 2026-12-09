package portfolio;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import portfolio.pages.DemoQaTextBoxPage;

public class DemoQaTextBoxTest {
    private WebDriver driver;
    private DemoQaTextBoxPage textBoxPage;

    @BeforeMethod
    public void openForm() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        textBoxPage = new DemoQaTextBoxPage(driver);
        textBoxPage.open();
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
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
