package stepdefinitions;

import basepackage.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.cucumber.java.*;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;
import utility.ExtentReportManager;
import utility.LoggerHelper;

public class Hooks {

    private static ExtentReports extent = ExtentReportManager.getInstance();
    public static ThreadLocal<ExtentTest> scenarioTest = new ThreadLocal<>();
    Logger log = LoggerHelper.getLogger(Hooks.class);

    @Before
    public void setup(Scenario scenario) {
        log.info("***** Starting Scenario: " + scenario.getName() + " *****");

        String browser = Reporter.getCurrentTestResult()
                .getTestContext()
                .getCurrentXmlTest()
                .getParameter("browser");

        BaseClass.setDriver(browser);
        log.info("Launching browser: " + browser);

        ExtentTest test = extent.createTest(scenario.getName());
        scenarioTest.set(test);
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            final byte[] screenshot = ((TakesScreenshot) BaseClass.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failed Step Screenshot");

            scenarioTest.get().log(Status.FAIL, "Step Failed");
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            log.warn("Scenario Failed: " + scenario.getName());
            scenarioTest.get().log(Status.FAIL, "Scenario failed");
        } else {
            log.info("Scenario Passed: " + scenario.getName());
            scenarioTest.get().log(Status.PASS, "Scenario passed");
        }

        log.info("Closing browser and quitting WebDriver");
        BaseClass.quitDriver();
        scenarioTest.remove();
    }

    @AfterAll
    public static void tearDownAll() {
        extent.flush();
    }
}
