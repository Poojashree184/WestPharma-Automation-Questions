package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportManager {
    private static ExtentReports extent;
    private static ExtentTest test;

    public static void initReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/AutomationReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    public static void createTest(String name) {
        test = extent.createTest(name);
    }

    public static void log(String message) {
        test.info(message);
    }

    public static void flushReport() {
        extent.flush();
    }
}
