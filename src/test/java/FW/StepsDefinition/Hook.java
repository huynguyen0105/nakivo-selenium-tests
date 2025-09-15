package FW.StepsDefinition;

import FW.DriverManager.DriverManager;
import io.cucumber.java.*;

public class Hook {
    @Before
    public void setup(){
        DriverManager.initChromeDriver();
    }
    @After
    public void tearDown(){
        DriverManager.quitChromeDriver();
    }
}
