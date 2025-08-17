package StepDefinitions;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import Utils.ExtentReportUtil;

public class Hooks {
    @BeforeAll
    public static void setUpReport() {
        ExtentReportUtil.initReport("target/extent-report.html");
    }

    @AfterAll
    public static void tearDownReport() {
        ExtentReportUtil.flushReport();
    }
}
