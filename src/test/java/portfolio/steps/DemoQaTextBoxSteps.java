package portfolio.steps;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import portfolio.pages.DemoQaTextBoxPage;
import portfolio.support.FailureDiagnostics;

public class DemoQaTextBoxSteps {
    private WebDriver driver;
    private DemoQaTextBoxPage textBoxPage;

    @Given("I am on the DemoQA text box page")
    public void openTextBoxPage() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1440, 1000));
        textBoxPage = new DemoQaTextBoxPage(driver);
        textBoxPage.open();
    }

    @When("I enter the name {string} and email {string}")
    public void enterNameAndEmail(String name, String email) {
        textBoxPage.enterNameAndEmail(name, email);
    }

    @When("I submit the text box form")
    public void submitTextBoxForm() {
        textBoxPage.submit();
    }

    @Then("the submitted name is {string} and email is {string}")
    public void verifySubmittedNameAndEmail(String name, String email) {
        Assert.assertEquals(textBoxPage.getSubmittedName(), "Name:" + name);
        Assert.assertEquals(textBoxPage.getSubmittedEmail(), "Email:" + email);
    }

    @After
    public void closeBrowser(Scenario scenario) {
        if (driver != null) {
            try {
                if (scenario.isFailed()) {
                    FailureDiagnostics.capture(driver, scenario.getName(), scenario);
                }
            } finally {
                driver.quit();
            }
        }
    }
}
