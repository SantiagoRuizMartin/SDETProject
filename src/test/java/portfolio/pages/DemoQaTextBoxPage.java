package portfolio.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoQaTextBoxPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By nameInput = By.id("userName");
    private final By emailInput = By.id("userEmail");
    private final By submitButton = By.id("submit");
    private final By submittedName = By.cssSelector("#output #name");
    private final By submittedEmail = By.cssSelector("#output #email");

    public DemoQaTextBoxPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://demoqa.com/text-box");
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
    }

    public void enterNameAndEmail(String name, String email) {
        fill(nameInput, name);
        fill(emailInput, email);
    }

    public void submit() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        // Keep the click point away from the page's fixed footer.
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", button);
        button.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(submittedName));
        wait.until(ExpectedConditions.visibilityOfElementLocated(submittedEmail));
    }

    public String getSubmittedName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(submittedName))
                .getText();
    }

    public String getSubmittedEmail() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(submittedEmail))
                .getText();
    }

    private void fill(By locator, String value) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        input.clear();
        input.sendKeys(value);
    }
}
