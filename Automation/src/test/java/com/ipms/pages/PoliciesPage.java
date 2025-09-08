package com.ipms.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PoliciesPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // locators for create flow (these must match your frontend ids)
    private By createPolicyBtn = By.id("createPolicyBtn");   // button on /policies
    private By holderInput = By.id("holderName");           // form input
    private By ageInput = By.id("age");                     // form input
    private By coverageInput = By.id("coverage");           // form input
    private By policyTypeSelect = By.id("policyType");      // form select
    private By createBtn = By.id("createBtn");              // form submit

    public PoliciesPage(WebDriver d){
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Navigate to /policies. This method DOES NOT touch the table.
     * Use openAndCreatePolicy(...) to create a policy immediately after opening.
     */
    public void open(){
        driver.get("http://localhost:5173/policies");
        // intentionally do nothing with table rows/columns
    }

    /**
     * Full flow:
     *  - Open /policies
     *  - Click "Create New Policy"
     *  - Fill the form and click Create
     *
     *  This method will wait for elements to be visible before acting.
     */
    public void openAndCreatePolicy(String holderName, int age, double coverage, String policyType){
        // go to policies page
        driver.get("http://localhost:5173/policies");

        // wait and click create new policy button
        WebElement createBtnOnList = wait.until(ExpectedConditions.elementToBeClickable(createPolicyBtn));
        createBtnOnList.click();

        // wait for the form inputs to appear and fill them
        WebElement holder = wait.until(ExpectedConditions.visibilityOfElementLocated(holderInput));
        holder.clear();
        holder.sendKeys(holderName);

        WebElement ageEl = wait.until(ExpectedConditions.visibilityOfElementLocated(ageInput));
        ageEl.clear();
        ageEl.sendKeys(String.valueOf(age));

        WebElement covEl = wait.until(ExpectedConditions.visibilityOfElementLocated(coverageInput));
        covEl.clear();
        // coverage might be large; send as long/int string
        covEl.sendKeys(String.valueOf((long) coverage));

        WebElement typeSel = wait.until(ExpectedConditions.visibilityOfElementLocated(policyTypeSelect));
        typeSel.sendKeys(policyType); // works for standard <select> when sending the option value

        // click the create button on the form
        WebElement createFormBtn = wait.until(ExpectedConditions.elementToBeClickable(createBtn));
        createFormBtn.click();

        // after submit, the frontend navigates back to /policies in your current app.
        // If needed, you can wait for navigation or confirmation message here.
    }
}
