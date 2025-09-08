package com.ipms.tests;

import com.ipms.base.BaseTest;
import com.ipms.pages.LoginPage;
import com.ipms.pages.Claim;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ClaimTest extends BaseTest {

    @Test
    public void testCreateClaim() {
        // login first
        LoginPage login = new LoginPage(driver);
        login.open();
        login.login("admin@demo", "pass");

        // create a new claim
        Claim cp = new Claim(driver);
        cp.open();
        cp.createClaim("1", 5000, "Accident repair claim");

        // verify redirect to claims list page
        Assert.assertTrue(driver.getCurrentUrl().contains("/claims"));

     
    }
}
