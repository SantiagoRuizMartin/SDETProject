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
import portfolio.pages.DemoQaCheckBox;
import portfolio.support.FailureDiagnostics;

public class DemoQaCheckboxSteps {
    private WebDriver driver;
    private DemoQaCheckBox checkBoxPage;

    @Given("I am on the DemoQA checkbox page")
    public void openCheckboxPage() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1440, 1000));
        checkBoxPage = new DemoQaCheckBox(driver);
        checkBoxPage.open();
    }

    @When("I click on the home checkbox")
    public void iClickOnTheHomeCheckbox() {
        checkBoxPage.clickOnHomeCkeckBox();
    }

    @Then("All the checkboxes should be checked")
    public void allTheCheckboxesShouldBeChecked() {
        Assert.assertTrue(checkBoxPage.getDesktopCheckBoxStatus(), "Desktop checkbox is not checked");
        Assert.assertTrue(checkBoxPage.getDocumentsCheckBoxStatus(), "Documents checkbox is not checked");
        Assert.assertTrue(checkBoxPage.getDownloadsCheckBoxStatus(), "Downloads checkbox is not checked");
    }

    @When("I click on expand all button")
    public void iClickOnExpandAllButton() {
        checkBoxPage.clickOnExpandAllButton();
    }

    @Then("All the checkboxes should be unchecked")
    public void allTheCheckboxesShouldBeUnchecked() {
        Assert.assertFalse(checkBoxPage.getDesktopCheckBoxStatus(), "Desktop checkbox is not unchecked");
        Assert.assertFalse(checkBoxPage.getDocumentsCheckBoxStatus(), "Documents checkbox is not unchecked");
        Assert.assertFalse(checkBoxPage.getDownloadsCheckBoxStatus(), "Downloads checkbox is not unchecked");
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
