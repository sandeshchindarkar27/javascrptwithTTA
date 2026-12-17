package com.hrms.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentTestListener implements ITestListener {
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void setCurrentDriver(WebDriver webDriver) {
        driver.set(webDriver);
    }

    @Override
    public void onStart(org.testng.ITestContext context) {
        new File("reports").mkdirs();
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/HRMS_Login_Automation_Report.html");
        spark.config().setReportName("HRMS Login Automation Report");
        spark.config().setDocumentTitle("Automation Test Results");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Application", "HRMS");
        extent.setSystemInfo("Tester", "Automation Tester");
        extent.setSystemInfo("Environment", "Configured in config.properties");
    }

    @Override
    public void onTestStart(ITestResult result) {
        test.set(extent.createTest(result.getMethod().getMethodName(),
                result.getMethod().getDescription()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, result.getThrowable());
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
    }

    public static void attachFailureScreenshot(WebDriver webDriver, String testName) {
        try {
            File source = ((TakesScreenshot) webDriver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String destination = "test-output/screenshots/" + testName + "_" + timestamp + ".png";
            new File("test-output/screenshots").mkdirs();
            FileUtils.copyFile(source, new File(destination));
            test.get().addScreenCaptureFromPath("../../" + destination);
        } catch (Exception e) {
            test.get().warning("Screenshot could not be captured: " + e.getMessage());
        }
    }
}
