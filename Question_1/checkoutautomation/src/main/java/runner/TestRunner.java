package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",      // Path to your .feature files
    glue = "stepdefinitions",                      // Package for step definitions and hooks
    plugin = {
        "pretty",
        "html:target/cucumber-reports.html",
        "json:target/cucumber.json"
        },
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}