package com.ipms.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PolicyFormPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // prefer id locators if frontend has them; otherwise you can keep xpaths
    private By holderNameBy = By.id("holderName");
    private By ageBy = By.id("age");
    private By coverageBy = By.id("coverage");
    private By typeBy = By.id("policyType");
    private By submitBy = By.id("createBtn");

    // fallbacks (if ids not present)
    private By holderNameXpath = By.xpath("//label[contains(.,'Holder Name')]/following::input[1]");
    private By ageXpath = By.xpath("//label[contains(.,'Age')]/following::input[1]");
    private By coverageXpath = By.xpath("//label[contains(.,'Coverage')]/following::input[1]");
    private By typeXpath = By.xpath("//label[contains(.,'Policy Type')]/following::select[1]");
    private By submitXpath = By.xpath("//button[contains(.,'Create')]");

    public PolicyFormPage(WebDriver d){
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open(){
        driver.get("http://localhost:5173/policies/new");
        // wait for form to be visible (use holder input as indicator)
        if (isElementPresent(holderNameBy)) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(holderNameBy));
        } else {
            wait.until(ExpectedConditions.visibilityOfElementLocated(holderNameXpath));
        }
    }

    public void createPolicy(String holder, int ageVal, double coverageVal, String policyType){
        // choose locator (id preferred)
        By holderLocator = isElementPresent(holderNameBy) ? holderNameBy : holderNameXpath;
        By ageLocator = isElementPresent(ageBy) ? ageBy : ageXpath;
        By coverageLocator = isElementPresent(coverageBy) ? coverageBy : coverageXpath;
        By typeLocator = isElementPresent(typeBy) ? typeBy : typeXpath;
        By submitLocator = isElementPresent(submitBy) ? submitBy : submitXpath;

        WebElement holderEl = wait.until(ExpectedConditions.elementToBeClickable(holderLocator));
        holderEl.clear();
        holderEl.sendKeys(holder);

        WebElement ageEl = wait.until(ExpectedConditions.elementToBeClickable(ageLocator));
        ageEl.clear();
        ageEl.sendKeys(String.valueOf(ageVal));

        WebElement covEl = wait.until(ExpectedConditions.elementToBeClickable(coverageLocator));
        covEl.clear();
        covEl.sendKeys(String.valueOf((long) Math.round(coverageVal)));

        // handle native select
        WebElement typeEl = wait.until(ExpectedConditions.visibilityOfElementLocated(typeLocator));
        try {
            Select sel = new Select(typeEl);
            sel.selectByValue(policyType.toUpperCase());
        } catch (Exception e) {
            // fallback: try sending keys (works for simple selects or inputs)
            typeEl.sendKeys(policyType);
        }

        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitLocator));
        submitBtn.click();

        // wait for navigation back to /policies OR for a confirmation message.
        // Adjust according to front-end behavior. Example: wait for URL change.
        wait.until(ExpectedConditions.urlContains("/policies"));
    }

    // simple helper to check presence without throwing
    private boolean isElementPresent(By locator){
        try {
            return !driver.findElements(locator).isEmpty();
        } catch (Exception e){
            return false;
        }
    }
}
