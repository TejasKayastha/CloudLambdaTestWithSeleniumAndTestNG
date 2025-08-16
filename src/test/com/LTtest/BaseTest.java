package com.LTtest;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseTest {
    protected static WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeSuite
    public void startReport() {
        ExtentSparkReporter reporter = new ExtentSparkReporter("report.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }

    @AfterSuite
    public void endReport() {
        extent.flush();
    }

    @AfterMethod
    public void captureFailure(ITestResult result) throws IOException {
        if (result.getStatus() == ITestResult.FAILURE) {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String path = "screenshots/" + result.getName() + ".png";
            FileUtils.copyFile(src, new File(path));
            test.fail("Test Failed, screenshot: " + test.addScreenCaptureFromPath(path));
        }
    }
}
