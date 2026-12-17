package com.hrms.tests;

import com.hrms.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(priority = 1, description = "Verify valid user can login successfully")
    public void validLoginShouldOpenDashboard() {
        String[] validData = TestDataReader.getRow("valid");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login(validData[0], validData[1]);

        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Valid credentials should open the HRMS dashboard.");
    }

    @Test(priority = 2, description = "Verify invalid user receives an authentication error")
    public void invalidLoginShouldShowErrorMessage() {
        String[] invalidData = TestDataReader.getRow("invalid");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login(invalidData[0], invalidData[1]);

        String error = loginPage.getErrorMessage();
        Assert.assertFalse(error.trim().isEmpty(),
                "Invalid credentials should display an authentication error.");
    }
}
