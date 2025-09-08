package com.ipms.tests;

import com.ipms.base.BaseTest;
import com.ipms.pages.LoginPage;
import com.ipms.pages.PaymentPage;
import org.testng.annotations.Test;

public class PaymentTest extends BaseTest {

    @Test
    public void testProcessPayment() {
        // Step 1: login
        LoginPage login = new LoginPage(driver);
        login.open();
        login.login("admin@demo", "pass");

        // Step 2: open and process payment
        PaymentPage pp = new PaymentPage(driver);
        pp.open();
        pp.makePayment("3", "3000");
    }
}
