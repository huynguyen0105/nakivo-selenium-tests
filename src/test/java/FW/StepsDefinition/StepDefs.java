package FW.StepsDefinition;

import FW.DriverManager.DriverManager;
import FW.Pages.LoginPage;

import FW.Ultis.CommonMethods;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class StepDefs {
    public static WebDriver driver;

    @Given("^I navigate to localhost URL$")
    public void openTheChromeAndStartApplication() {
        driver = DriverManager.getDriver();
        driver.get((String) CommonMethods.getData("SystemData.json").get("url"));
    }

    @When("^I login Username: (.*) and Password: (.*) on Login Page$")
    public void userEnterUsernameAndPassword(String username, String password) {
        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.loginToSauceDemo(username,password);
    }
}
