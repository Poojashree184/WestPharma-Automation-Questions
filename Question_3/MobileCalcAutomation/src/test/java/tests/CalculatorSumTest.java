package tests;

import base.DriverSetup;
import pages.CalculatorPage;
import reports.ReportManager;

public class CalculatorSumTest {
    public static void main(String[] args) {
        ReportManager.initReport();
        ReportManager.test = ReportManager.extent.createTest("Calculator SUM Test");

        try {
            DriverSetup.initDriver();
            ReportManager.test.info("Driver initialized");

            CalculatorPage calc = new CalculatorPage();

            calc.tapDigit("com.coloros.calculator:id/digit_7");
            ReportManager.test.pass("Tapped 7");

            calc.tapAdd();
            ReportManager.test.pass("Tapped +");

            calc.tapDigit("com.coloros.calculator:id/digit_3");
            ReportManager.test.pass("Tapped 3");

            calc.tapEquals();
            ReportManager.test.pass("Tapped =");

            String result = calc.getResult();
            ReportManager.test.info("Result fetched: " + result);

            if (result.equals("10")) {
                ReportManager.test.pass("Test Passed: 7 + 3 = " + result);
            } else {
                ReportManager.test.fail("Test Failed: Expected 10 but got " + result);
            }

            DriverSetup.quitDriver();
            ReportManager.test.info("Driver closed");

        } catch (Exception e) {
            ReportManager.test.fail("Exception: " + e.getMessage());
        }

        ReportManager.flushReport();
    }
}
