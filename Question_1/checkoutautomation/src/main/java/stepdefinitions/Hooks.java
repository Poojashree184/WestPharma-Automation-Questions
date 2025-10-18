package stepdefinitions;

import io.cucumber.java.Before;
import utils.DriverFactory;
import utils.ReportManager;
import io.cucumber.java.After;

public class Hooks {

    @Before
    public void setup() {
        DriverFactory.getDriver();           // Launch browser
        ReportManager.initReport();          // Start report
    }

    @After
    public void tearDown() {
        DriverFactory.driver.quit();         // Close browser
        ReportManager.flushReport();         // Save report
    }
}
