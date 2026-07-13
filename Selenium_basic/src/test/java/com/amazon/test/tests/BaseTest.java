package com.amazon.test.tests;

import com.amazon.test.config.ConfigReader;
import com.amazon.test.utils.DriverFactory;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BaseTest {
    protected static ExtentReports extentReports;
    protected static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public static ExtentTest getTest() {
        return extentTest.get();
    }

    @BeforeSuite
    public void setupSuite() {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String reportDir = "test-output/ExtentReports";
        File dir = new File(reportDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        String reportPath = reportDir + "/ExtentReport_" + timestamp + ".html";
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setReportName("Amazon Automation Test Report");
        sparkReporter.config().setDocumentTitle("Amazon Test Execution");

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
    }

    @AfterSuite
    public void tearDownSuite() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }

    @BeforeMethod
    public void setUp(Method method) {
        DriverFactory.initDriver();
        DriverFactory.getDriver().get(ConfigReader.getUrl());

        ExtentTest test = extentReports.createTest(method.getName());
        extentTest.set(test);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        ExtentTest test = getTest();
        if (test != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
                
                if (DriverFactory.getDriver() != null) {
                    try {
                        String briefDesc = "Failure";
                        if (result.getThrowable() != null && result.getThrowable().getMessage() != null) {
                            String msg = result.getThrowable().getMessage();
                            String firstLine = msg.split("\\r?\\n")[0];
                            briefDesc = firstLine.replaceAll("[^a-zA-Z0-9_ -]", "_").trim().replaceAll("\\s+", "_");
                            if (briefDesc.length() > 50) {
                                briefDesc = briefDesc.substring(0, 50);
                            }
                            if (briefDesc.isEmpty()) {
                                briefDesc = "Failure";
                            }
                        }
                        
                        String screenshotName = result.getMethod().getMethodName() + "_" + briefDesc + ".png";
                        File screenshotsDir = new File("test-output/screenshots");
                        if (!screenshotsDir.exists()) {
                            screenshotsDir.mkdirs();
                        }
                        
                        File screenshotFile = new File(screenshotsDir, screenshotName);
                        File srcFile = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);
                        FileHandler.copy(srcFile, screenshotFile);
                        
                        test.fail("Screenshot on failure:", 
                            MediaEntityBuilder.createScreenCaptureFromPath(screenshotFile.getAbsolutePath()).build());
                    } catch (Exception e) {
                        test.fail("Failed to capture screenshot: " + e.getMessage());
                    }
                }
            } else if (result.getStatus() == ITestResult.SKIP) {
                test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                test.log(Status.PASS, "Test Passed");
            }
        }

        DriverFactory.quitDriver();
        extentTest.remove();
    }
}
