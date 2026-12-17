package com.hrms.tests;

import com.hrms.framework.DriverFactory;
import com.hrms.listeners.ExtentTestListener;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createDriver();
        ExtentTestListener.setCurrentDriver(driver);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE && driver != null) {
            ExtentTestListener.attachFailureScreenshot(driver, result.getName());
        }
        if (driver != null) driver.quit();
    }
}
