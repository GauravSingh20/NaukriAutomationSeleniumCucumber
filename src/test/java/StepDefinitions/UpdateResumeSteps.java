package StepDefinitions;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.cdimascio.dotenv.Dotenv;

import java.time.Duration;
import Utils.ScreenshotUtil;
import Utils.ExtentReportUtil;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.Scenario;

public class UpdateResumeSteps {
    WebDriver driver;
    Dotenv dotenv = Dotenv.load(); // Load variables from .env file
    ExtentTest test;

    @io.cucumber.java.Before
    public void beforeScenario(Scenario scenario) {
        test = ExtentReportUtil.createTest(scenario.getName(), scenario.getUri() != null ? scenario.getUri().toString() : "");
    }

    @Given("User navigates to Naukri login page")
    public void user_navigates_to_naukri_login_page() throws InterruptedException {
        try {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.naukri.com/nlogin/login");
            Thread.sleep(4000);
            ScreenshotUtil.takeScreenshot(driver, "NaukriLoginPage");
            test.pass("Navigated to Naukri login page");
        } catch (Exception e) {
            test.fail("Failed to navigate to Naukri login page: " + e.getMessage());
            throw e;
        }
    }

    @When("User logs in with username and password")
    public void user_logs_in() throws InterruptedException {
        try {
            driver.findElement(By.xpath("//a[text()='Login']")).click(); 
            Thread.sleep(4000); 

            // Handle iframe if present
            try {
                WebElement loginFrame = driver.findElement(By.tagName("iframe"));
                driver.switchTo().frame(loginFrame);
                test.info("Switched to login iframe.");
            } catch (NoSuchElementException e) {
                test.info("No iframe found, continuing normally.");
            }

            // Fetch credentials from .env file
            String username = dotenv.get("NAUKRI_USERNAME");
            String password = dotenv.get("NAUKRI_PASSWORD");

            driver.findElement(By.id("usernameField")).sendKeys(username);
            driver.findElement(By.id("passwordField")).sendKeys(password);
            driver.findElement(By.xpath("//button[text()='Login']")).click();
            ScreenshotUtil.takeScreenshot(driver, "AfterLoginAttempt");
            test.pass("Logged in with username and password");
        } catch (Exception e) {
            test.fail("Login failed: " + e.getMessage());
            throw e;
        }
    }

    @And("User navigates to profile section")
    public void user_navigates_to_profile_section() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement viewProfile = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='View']")));
            viewProfile.click();
            ScreenshotUtil.takeScreenshot(driver, "ProfileSection");
            test.pass("Navigated to profile section");
        } catch (Exception e) {
            test.fail("Failed to navigate to profile section: " + e.getMessage());
            throw e;
        }
    }

    @And("User makes a minor update to the resume headline")
    public void user_updates_resume_headline() throws InterruptedException {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement edit = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[contains(text(),'Resume headline')]/following-sibling::span[contains(@class, 'edit')]")
            ));
            edit.click();

            Thread.sleep(4000);
            WebElement headlineField = driver.findElement(By.xpath("//textarea"));
            headlineField.sendKeys(" "); 
            headlineField.sendKeys(Keys.BACK_SPACE);

            ScreenshotUtil.takeScreenshot(driver, "ResumeHeadlineEdited");
            test.pass("Minor update made to resume headline");
        } catch (Exception e) {
            test.fail("Failed to update resume headline: " + e.getMessage());
            throw e;
        }
    }

    @Then("User saves and verifies the headline update")
    public void user_saves_and_verifies_headline_update() {
        try {
            driver.findElement(By.xpath("//button[text()='Save']")).click();
            ScreenshotUtil.takeScreenshot(driver, "HeadlineUpdateSaved");
            test.pass("Resume headline update saved");
        } catch (Exception e) {
            test.fail("Failed to save resume headline: " + e.getMessage());
            throw e;
        }
    }

    @And("User logs out")
    public void user_logs_out() {
        try {
            driver.findElement(By.xpath("//img[@alt='naukri user profile img']")).click();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='Logout']")));
            logout.click();
            ScreenshotUtil.takeScreenshot(driver, "LoggedOut");
            test.pass("User logged out successfully");
            driver.quit();
        } catch (Exception e) {
            test.fail("Failed to log out: " + e.getMessage());
            if (driver != null) driver.quit();
            throw e;
        }
    }
}
