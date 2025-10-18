package tests;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.appium.java_client.windows.WindowsDriver;
import org.testng.annotations.*;
import pages.AlarmsClockPage;
import utils.DriverManager;

public class TimerTest {
    ExtentReports report;
    ExtentTest test;

    @BeforeClass
    public void setup() throws Exception {
        DriverManager.initDriver();
        report = new ExtentReports();
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
        report.attachReporter(spark);
        test = report.createTest("Windows Timer Test");
    }

    @Test
    public void createTimer() {
        AlarmsClockPage page = new AlarmsClockPage(DriverManager.driver);
        page.clickTimerTab();
        page.addNewTimer();
        page.setTimer("TestTimer", 2);
        test.pass("Timer created successfully");
    }

    @AfterClass
    public void tearDown() {
        DriverManager.quitDriver();
        report.flush();
    }
}