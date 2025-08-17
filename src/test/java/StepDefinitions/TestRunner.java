package StepDefinitions;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Features",  // Path to feature files
    glue = "StepDefinitions",  // Path to step definitions
    plugin = {"pretty", "html:target/cucumber-reports.html"}, // Reports
    monochrome = true
)
public class TestRunner {
}