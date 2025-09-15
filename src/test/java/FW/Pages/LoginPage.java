package FW.Pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {
    @FindBy(id = "//input[@id='ext-gen1178']")
    WebElement usernameInput;

    @FindBy(id = "//input[@id='ext-gen1183']")
    WebElement passwordInput;

    @FindBy(xpath = "//div[@id='augmentedButton-1043']")
    WebElement loginButton;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(this.driver,this);
    }

    public void loginToSauceDemo(String username, String password){
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        loginButton.click();
    }

}
