package portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoQaCheckBox {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By homeCheckTitle = By.className("text-center");
    private final By homeCheckBox = By.cssSelector("[role='checkbox'][aria-label='Select Home']");
    private final By desktopCheckbox = By.cssSelector("[role='checkbox'][aria-label='Select Desktop']");
    private final By documentsCheckbox = By.cssSelector("[role='checkbox'][aria-label='Select Documents']");
    private final By downloadsCheckbox = By.cssSelector("[role='checkbox'][aria-label='Select Downloads']");
    private final By expandAllButton = By.className("rc-tree-switcher");

    public DemoQaCheckBox(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://demoqa.com/checkbox");
        wait.until(ExpectedConditions.visibilityOfElementLocated(homeCheckTitle));
    }

    public void clickOnHomeCkeckBox() {
        wait.until(ExpectedConditions.elementToBeClickable(homeCheckBox)).click();
    }

    public boolean getDesktopCheckBoxStatus() {
        WebElement checkbox = wait.until(
                ExpectedConditions.presenceOfElementLocated(desktopCheckbox));

        return "true".equals(checkbox.getDomAttribute("aria-checked"));
    }

    public boolean getDocumentsCheckBoxStatus() {
        WebElement checkbox = wait.until(
                ExpectedConditions.presenceOfElementLocated(documentsCheckbox));

        return "true".equals(checkbox.getDomAttribute("aria-checked"));
    }

    public boolean getDownloadsCheckBoxStatus() {
        WebElement checkbox = wait.until(
                ExpectedConditions.presenceOfElementLocated(downloadsCheckbox));

        return "true".equals(checkbox.getDomAttribute("aria-checked"));
    }

    public void clickOnExpandAllButton() {
        wait.until(ExpectedConditions.elementToBeClickable(expandAllButton)).click();
    }
}
