package base;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Reportclass {

    private static ExtentReports extent;

    // Initialize and return ExtentReports
    public static ExtentReports getReportObject() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir")
                    + "\\Reports\\AutomationReport_" + timestamp() + ".html";

            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
            reporter.config().setDocumentTitle("Automation Test Report");
            reporter.config().setReportName("Functional Test Execution");
            reporter.config().setTheme(Theme.DARK);

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Host Name", "Localhost");
            extent.setSystemInfo("OS", "Windows 11");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Tester", "Gayathry S A");
        }
        return extent;
    }

    // Capture and return screenshot path
    public static String screenshotMethod(WebDriver driver, String screenshotName) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String screenshotPath = System.getProperty("user.dir")
                + "\\Reports\\Screenshots\\" + screenshotName + "_" + timestamp() + ".png";

        File dest = new File(screenshotPath);
        dest.getParentFile().mkdirs(); 

        FileHandler.copy(src, dest);
        return screenshotPath;
    }

   
    private static String timestamp() {
        return new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    }
}
