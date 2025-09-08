package com.ipms.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Claim {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators for the claim form
    private By policyInput = By.id("policyId");
    private By amountInput = By.id("amount");
    private By descInput = By.id("description");
    private By submitBtn = By.id("submitClaimBtn"); // make sure frontend has this id

    public Claim(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open new claim page
    public void open() {
        driver.get("http://localhost:5173/claims/new");
        wait.until(ExpectedConditions.visibilityOfElementLocated(policyInput));
    }

    // Fill and submit claim
    public void createClaim(String policy, double amount, String description) {
        try {
            WebElement pol = wait.until(ExpectedConditions.elementToBeClickable(policyInput));
            pol.clear();
            pol.sendKeys(policy);
            Thread.sleep(7000); // wait 10s after entering policy

            WebElement amt = wait.until(ExpectedConditions.elementToBeClickable(amountInput));
            amt.clear();
            amt.sendKeys(String.valueOf(amount));
            Thread.sleep(6000); // wait 10s after entering amount

            WebElement desc = wait.until(ExpectedConditions.elementToBeClickable(descInput));
            desc.clear();
            desc.sendKeys(description);
            Thread.sleep(7000); // wait 10s after entering description

            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
            btn.click();

            // wait until redirected to /claims
            wait.until(ExpectedConditions.urlContains("/claims"));

            // pause another 7 seconds after redirect (optional)
            Thread.sleep(7000);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


}
