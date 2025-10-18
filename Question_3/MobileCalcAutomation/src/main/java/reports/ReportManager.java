package reports;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class ReportManager 
{
    public static ExtentReports extent;
    public static ExtentTest test;

    public static void initReport() {
        ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter("reports/CalculatorTestReport.html");
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
    }

    public static void flushReport() {
        extent.flush();
    }
}