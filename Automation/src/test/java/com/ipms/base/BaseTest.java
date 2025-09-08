package com.ipms.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.ipms.utils.TestListener;

import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners({TestListener.class})
public class BaseTest {
    public WebDriver driver;
    protected static ExtentReports extent;

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite(ITestContext ctx) {
        ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReports/ExtentReport.html");
        spark.config().setDocumentTitle("IPMS Automation Report");
        spark.config().setReportName("IPMS Regression Suite");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        if (extent != null) {
            extent.flush();
        }
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        // Setup and launch Firefox only
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
