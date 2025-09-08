package com.ipms.utils;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.ExtentTest;
import com.ipms.base.BaseTest;
import org.testng.*;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Object testInstance = result.getInstance();
        WebDriver driver = null;

        // Retrieve WebDriver from BaseTest if available
        if (testInstance instanceof BaseTest) {
            driver = ((BaseTest) testInstance).driver;
        }

        try {
            if (driver != null) {
                // Take screenshot
                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                String screenshotPath = "target/screenshots/" + result.getName() + "_" + UUID.randomUUID() + ".png";
                File target = new File(screenshotPath);
                target.getParentFile().mkdirs();
                Files.copy(src.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);

                // Attach screenshot to ExtentReports if test exists
                ITestContext context = result.getTestContext();
                ExtentTest test = (ExtentTest) context.getAttribute("extentTest");
                if (test != null) {
                    test.fail("Screenshot on failure", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Other ITestListener methods can remain empty if not used
    @Override public void onTestStart(ITestResult result) {}
    @Override public void onTestSuccess(ITestResult result) {}
    @Override public void onTestSkipped(ITestResult result) {}
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
    @Override public void onStart(ITestContext context) {}
    @Override public void onFinish(ITestContext context) {}
}
