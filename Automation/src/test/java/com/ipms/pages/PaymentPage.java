package com.ipms.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators from your input
    private By paymentsBtn = By.xpath("//button[normalize-space()='Payments']");
    private By policyInput = By.xpath("//div[@class='container']//div[1]//input[1]");
    private By policyLabel = By.xpath("//label[normalize-space()='Policy ID']");
    private By amountInput = By.xpath("//div[2]//input[1]");
    private By amountLabel = By.xpath("//label[normalize-space()='Amount']");
    private By processBtn = By.xpath("//button[@type='submit']");

    public PaymentPage(WebDriver d) {
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open payment form from Payments button
    public void open() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(paymentsBtn));
        btn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(policyLabel));
    }

    // Fill form and submit
    public void makePayment(String policyId, String amount) {
        WebElement pol = wait.until(ExpectedConditions.elementToBeClickable(policyInput));
        pol.clear();
        pol.sendKeys(policyId);

        WebElement amt = wait.until(ExpectedConditions.elementToBeClickable(amountInput));
        amt.clear();
        amt.sendKeys(amount);

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(processBtn));
        btn.click();
    }
}
