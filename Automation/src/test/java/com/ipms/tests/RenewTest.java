package com.ipms.tests;

import com.ipms.base.BaseTest;
import com.ipms.pages.LoginPage;
import com.ipms.pages.RenewPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RenewTest extends BaseTest {

    /**
     * Renew a policy for a given holder and wait until the status becomes the expected status.
     * Uses retries + explicit waits to handle timing/staleness.
     */
    @Test
    public void testPolicyRenewal() throws InterruptedException {
        // login as admin
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("admin@demo", "pass");

        // small wait for login to settle — replace with explicit wait in LoginPage if available
        Thread.sleep(500);

        RenewPage rp = new RenewPage(driver);
        rp.open();

        String holder = "Rajesh Kumar"; // pick a test policy holder with EXPIRED status
        String before = rp.getPolicyStatus(holder);
        System.out.println("Before renewal status: " + before);

        // perform renewal
        rp.renewPolicy(holder);

        // Expected status after renewal (adjust to your app's exact text, e.g. "Active", "Renewed", "CURRENT")
        final String expectedStatus = "Active";

        // Wait & retry strategy:
        //  - Try up to 3 attempts: on each attempt we wait up to 5-8 seconds for the status to become expected.
        //  - If not found, refresh the page and try again (helps if the DOM replaced or the data comes from server).
        int maxAttempts = 3;
        int attempt = 0;
        boolean success = false;
        Exception lastException = null;

        while (attempt < maxAttempts && !success) {
            attempt++;
            try {
                System.out.println("Waiting for policy status update (attempt " + attempt + ")...");
                // Wait up to 8 seconds for the status to equal expectedStatus
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
                boolean conditionMet = wait.until(new ExpectedCondition<Boolean>() {
                    @Override
                    public Boolean apply(org.openqa.selenium.WebDriver d) {
                        try {
                            String current = rp.getPolicyStatus(holder);
                            System.out.println("  observed status: '" + current + "'");
                            if (current == null) return false;
                            return current.trim().equalsIgnoreCase(expectedStatus);
                        } catch (Exception e) {
                            // element might be stale or temporarily missing; return false to keep waiting
                            return false;
                        }
                    }

                    @Override
                    public String toString() {
                        return "policy '" + holder + "' status to become '" + expectedStatus + "'";
                    }
                });

                if (conditionMet) {
                    success = true;
                    break;
                }
            } catch (TimeoutException te) {
                System.out.println("  timeout waiting for status on attempt " + attempt + ": " + te.getMessage());
                lastException = te;
            } catch (Exception e) {
                lastException = e;
                System.out.println("  exception while waiting: " + e.getMessage());
            }

            // If not success yet, refresh the view and try again (helps if a new DOM is loaded)
            try {
                System.out.println("Refreshing page and retrying...");
                rp.open(); // or driver.navigate().refresh(); choose the one that ensures same page context
                // small pause to let things load after refresh
                Thread.sleep(600);
            } catch (Exception e) {
                System.out.println("  error during refresh: " + e.getMessage());
            }
        }

        // Final status check to assert and print final observations
        String after = rp.getPolicyStatus(holder);
        System.out.println("Final observed status after renewal attempts: " + after);

        if (!success) {
            String msg = "Policy status did not become '" + expectedStatus + "' after renewal. Final status: '" + after + "'";
            if (lastException != null) {
                msg += " (lastException: " + lastException.getMessage() + ")";
            }
            Assert.fail(msg);
        }

        // If we get here, renewal succeeded (status matched)
        Assert.assertEquals(after.trim().toLowerCase(), expectedStatus.toLowerCase(), "Policy renewal status check");
        System.out.println("✅ Policy renewal verified: " + holder + " -> " + after);
    }
}
