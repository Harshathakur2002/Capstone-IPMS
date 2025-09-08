package com.ipms.tests;

import com.ipms.base.BaseTest;
import com.ipms.pages.PremiumCal;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PremiumCalTest extends BaseTest {

    @Test
    public void testPremiumCalculation() {
        PremiumCal calc = new PremiumCal(driver);
        calc.open();

        // Example input
        calc.calculatePremium("HEALTH", 30, 500000);

        String result = calc.getResult();
        System.out.println("Premium Result: " + result);

        // Basic validation: result should not be empty or null
        Assert.assertNotNull(result, "Premium result should not be null");
        Assert.assertTrue(result.length() > 0, "Premium result should not be empty");

        // Optional: you can also assert expected premium if you know the formula
        // Assert.assertEquals(result, "1500.0");
    }
}
