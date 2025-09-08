package com.ipms.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RenewPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By tableRows = By.cssSelector("table tbody tr");
    private By renewBtn = By.xpath(".//button[contains(text(),'Renew')]"); // button inside row
    private By statusCell = By.cssSelector("td:nth-child(9)"); // 9th col = Status

    public RenewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open Policies page
    public void open() {
        driver.get("http://localhost:5173/policies");
        wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));
    }

    // Renew a policy by holder name
    public void renewPolicy(String holderName) {
        List<WebElement> rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            String rowHolder = row.getAttribute("data-holder");
            if (holderName.equalsIgnoreCase(rowHolder)) {
                WebElement btn = row.findElement(renewBtn);
                btn.click();
                driver.switchTo().alert().accept(); // confirm dialog
                return;
            }
        }
        throw new RuntimeException("No row found for holder: " + holderName);
    }

    // Get status text of a policy row
    public String getPolicyStatus(String holderName) {
        List<WebElement> rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            String rowHolder = row.getAttribute("data-holder");
            if (holderName.equalsIgnoreCase(rowHolder)) {
                return row.findElement(statusCell).getText().trim();
            }
        }
        throw new RuntimeException("No row found for holder: " + holderName);
    }
}
