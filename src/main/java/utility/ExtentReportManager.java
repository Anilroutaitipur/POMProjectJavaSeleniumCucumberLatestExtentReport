package utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.Logger;

public class ExtentReportManager {
    private static ExtentReports extent;
    private static final Logger log = LoggerHelper.getLogger(ExtentReportManager.class);

    public static ExtentReports getInstance() {
        if (extent == null) {
            String path = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
            log.info("Creating Extent Report at: " + path);

            ExtentSparkReporter spark = new ExtentSparkReporter(path);
            spark.config().setReportName("Automation Test Report");
            spark.config().setDocumentTitle("Execution Results");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);

            // Add some environment/system info
            extent.setSystemInfo("Tester", "Anil Rout");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", "Firefox");

            log.info("Extent Report initialized successfully.");
        }
        return extent;
    }
}
