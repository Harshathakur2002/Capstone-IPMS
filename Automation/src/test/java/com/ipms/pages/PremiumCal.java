package com.ipms.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PremiumCal {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By typeBy = By.id("policyType");     // dropdown for policy type
    private By ageBy = By.id("age");             // input for age
    private By coverageBy = By.id("coverage");   // input for coverage amount
    private By calcBtnBy = By.id("calcBtn");     // button for calculate
    private By resultBy = By.id("premiumResult");// div/span where result is shown

    public PremiumCal(WebDriver d) {
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open Premium Calculation page
    public void open() {
        driver.get("http://localhost:5173/premium-calc");
        wait.until(ExpectedConditions.visibilityOfElementLocated(typeBy));
    }

    // Perform premium calculation
    public void calculatePremium(String policyType, int age, double coverage) {
        WebElement typeEl = wait.until(ExpectedConditions.visibilityOfElementLocated(typeBy));
        try {
            Select sel = new Select(typeEl);
            sel.selectByValue(policyType.toUpperCase()); // assumes backend expects uppercase
        } catch (Exception e) {
            typeEl.sendKeys(policyType); // fallback
        }

        WebElement ageEl = wait.until(ExpectedConditions.elementToBeClickable(ageBy));
        ageEl.clear();
        ageEl.sendKeys(String.valueOf(age));

        WebElement covEl = wait.until(ExpectedConditions.elementToBeClickable(coverageBy));
        covEl.clear();
        covEl.sendKeys(String.valueOf((long) Math.round(coverage)));

        WebElement calcBtn = wait.until(ExpectedConditions.elementToBeClickable(calcBtnBy));
        calcBtn.click();
    }

    // Get the result text after calculation
    public String getResult() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(resultBy)).getText();
    }
}
