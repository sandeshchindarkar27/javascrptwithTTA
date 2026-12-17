package com.hrms.pages;

import com.hrms.framework.ConfigReader;
import com.hrms.framework.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;
    private final WaitUtils waits;

    private final By username;
    private final By password;
    private final By loginButton;
    private final By errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new WaitUtils(driver);
        this.username = By.id(ConfigReader.get("login.username.id"));
        this.password = By.id(ConfigReader.get("login.password.id"));
        this.loginButton = By.id(ConfigReader.get("login.button.id"));
        this.errorMessage = By.id(ConfigReader.get("login.error.id"));
    }

    public void open() {
        driver.get(ConfigReader.get("base.url"));
        waits.visible(username);
    }

    public void login(String userName, String passWord) {
        waits.visible(username).clear();
        waits.visible(username).sendKeys(userName);
        waits.visible(password).clear();
        waits.visible(password).sendKeys(passWord);
        waits.clickable(loginButton).click();
    }

    public boolean isLoginSuccessful() {
        String dashboardLocator = ConfigReader.get("login.dashboard.xpath");
        return waits.urlContains("dashboard") || !waits.visible(By.xpath(dashboardLocator)).getText().isEmpty();
    }

    public String getErrorMessage() {
        return waits.visible(errorMessage).getText();
    }
}
