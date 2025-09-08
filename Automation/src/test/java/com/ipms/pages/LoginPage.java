package com.ipms.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    // Locators
    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By submitBtn = By.id("loginBtn");
    private By errorMsg = By.cssSelector(".error");
    private By logoutBtn = By.xpath("//button[normalize-space()='Logout']"); // 🔹 logout locator

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Open Login Page
    public void open() {
        driver.get("http://localhost:5173/login");
    }

    // Perform login
    public void login(String username, String password) {
        driver.findElement(emailInput).clear();
        driver.findElement(emailInput).sendKeys(username);

        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);

        driver.findElement(submitBtn).click();
    }

    // Perform logout
    public void logout() {
        driver.findElement(logoutBtn).click();
    }

    // Get error message (if any)
    public String getError() {
        try {
            return driver.findElement(errorMsg).getText();
        } catch (Exception e) {
            return null;
        }
    }
}
