package FW.DriverManager;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class DriverManager {
    static WebDriver driver;
    public static final String driverChorme = "src/main/resources/chromedriver.exe";

    public static WebDriver getDriver() {
        return driver;
    }

    public static void initChromeDriver(){
        System.setProperty("webdriver.chrome.driver", driverChorme);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    public static void quitChromeDriver(){
        driver.quit();
    }
}
