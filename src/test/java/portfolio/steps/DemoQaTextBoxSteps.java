package portfolio.steps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DemoQaTextBoxSteps {
    private WebDriver driver;
    private WebDriverWait wait;

    @Given("I am on the DemoQA text box page")
    public void openTextBoxPage() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/text-box");
    }

    @When("I enter the name {string} and email {string}")
    public void enterNameAndEmail(String name, String email) {
        WebElement nameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("userName")));
        nameInput.clear();
        nameInput.sendKeys(name);
        WebElement emailInput = driver.findElement(By.id("userEmail"));
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    @When("I submit the text box form")
    public void submitTextBoxForm() {
        WebElement submit = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("submit")));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", submit);
        submit.click();
    }

    @Then("the submitted name is {string} and email is {string}")
    public void verifySubmittedNameAndEmail(String name, String email) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.cssSelector("#output #name"), "Name:" + name));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.cssSelector("#output #email"), "Email:" + email));
        Assert.assertEquals(driver.findElement(By.cssSelector("#output #name")).getText(),
                "Name:" + name);
        Assert.assertEquals(driver.findElement(By.cssSelector("#output #email")).getText(),
                "Email:" + email);
    }

    @After("@demoqa")
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
