package portfolio.steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import portfolio.pages.DemoQaCheckBox;

public class DemoQaCheckboxSteps {
    private WebDriver driver;
    private DemoQaCheckBox checkBoxPage;

    @Given("I am on the DemoQA checkbox page")
    public void openCheckboxPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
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
    public void I_click_on_expand_all_button() {
        checkBoxPage.clickOnExpandAllButton();
    }

    @Then("All the checkboxes should be unchecked")
    public void All_the_checkboxes_should_be_unchecked() {
        Assert.assertFalse(checkBoxPage.getDesktopCheckBoxStatus(), "Desktop checkbox is not unchecked");
        Assert.assertFalse(checkBoxPage.getDocumentsCheckBoxStatus(), "Documents checkbox is not unchecked");
        Assert.assertFalse(checkBoxPage.getDownloadsCheckBoxStatus(), "Downloads checkbox is not unchecked");
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

}
