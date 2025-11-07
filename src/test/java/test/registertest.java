package test;

import java.io.IOException;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.baseclass;
import base.Reportclass;
import page.registerpage;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class registertest extends baseclass {

    ExtentReports extent;
    ExtentTest test;

    @BeforeTest
    public void setupReport() {
        extent = Reportclass.getReportObject();
        test = extent.createTest("Register Test");
    }

    @Test
    public void reg() throws InterruptedException, IOException {

        registerpage obj1 = new registerpage(driver);

        obj1.first();
        obj1.country("India");
        Thread.sleep(2000);
        obj1.region("Andhra Pradesh");

        obj1.input(
            "gaya11thry",
            "s1 a",
            "gayathri@gmail.com",
            "987456mnbv",
            "555",
            "luminar",
            "GA123 villa",
            "house num 32",
            "78945",
            "691536",
            "gayathry300701",
            "gayathry00101",
            "gayathry00101"
        );

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.contains("account")) {
            System.out.println(" Registration Successful");
            test.pass("User registered successfully");

            String path = Reportclass.screenshotMethod(driver, "RegSuccess");
            test.addScreenCaptureFromPath(path);
        } else {
            System.out.println(" Registration Failed");
            test.fail("Registration failed or incorrect redirection");

            String path = Reportclass.screenshotMethod(driver, "RegFailed");
            test.addScreenCaptureFromPath(path);
        }
    }

    @AfterTest
    public void tearDownReport() {
        extent.flush(); // generate report after all tests
    }
}
