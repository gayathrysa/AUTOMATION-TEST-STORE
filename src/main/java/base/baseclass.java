 package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class baseclass {

    public static WebDriver driver;
    public static ExtentReports extent;
    public static ExtentTest test;
    public String url = "https://automationteststore.com/";

    @BeforeTest
    public void setupReport() {
        // Initialize report ONCE before all tests
        extent = Reportclass.getReportObject();
    }

    @BeforeMethod
    public void browserLaunch() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(url);
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @AfterTest
    public void flushReport() {
        extent.flush();
    }
}
