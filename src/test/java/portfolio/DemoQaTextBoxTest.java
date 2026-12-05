package portfolio;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoQaTextBoxTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void openForm() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/text-box");
    }

    @Test
    public void displaysSubmittedNameAndEmail() {
        String name = "Santiago Ruiz";
        String email = "santiago@example.com";

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userName")))
                .sendKeys(name);
        driver.findElement(By.id("userEmail")).sendKeys(email);
        wait.until(ExpectedConditions.elementToBeClickable(By.id("submit"))).click();

        String submittedName = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.cssSelector("#output #name")))
                .getText();
        String submittedEmail = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.cssSelector("#output #email")))
                .getText();

        Assert.assertEquals(submittedName, "Name:" + name);
        Assert.assertEquals(submittedEmail, "Email:" + email);
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}