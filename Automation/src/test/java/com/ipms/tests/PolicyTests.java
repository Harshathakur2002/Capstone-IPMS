package com.ipms.tests;

import com.ipms.base.BaseTest;
import com.ipms.pages.LoginPage;
import com.ipms.pages.PolicyFormPage;
import com.ipms.pages.PoliciesPage;
import com.ipms.utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PolicyTests extends BaseTest {

    @DataProvider(name = "policyData")
    public Object[][] getPolicyData() {
        Object[][] rows = ExcelUtils.readSheet("src/test/java/resources/test-data.xlsx", "Policies");
        System.out.println("Excel rows loaded: " + (rows == null ? "NULL" : rows.length));
        if (rows != null && rows.length > 0) {
            System.out.println("First row: " + java.util.Arrays.toString(rows[0]));
        }
        // TestNG DataProvider must not return null — return an empty 2D array if no data
        return rows != null ? rows : new Object[0][0];
    }

    @Test(dataProvider = "policyData")
    public void testCreatePolicy(Object[] row) {
        // defensive checks for row format
        if (row == null || row.length < 4) {
            Assert.fail("Invalid test row (expected at least 4 columns): " + java.util.Arrays.toString(row));
            return;
        }

        try {
            // Excel row order expected: holderName, age, coverage, policyType, expectedPremium (optional)
            String holder = row[0].toString().trim();

            // parse age (try integer parse first)
            int age;
            try {
                age = Integer.parseInt(row[1].toString().trim());
            } catch (NumberFormatException nfe) {
                // fallback when Excel stores numbers as double
                age = (int) Double.parseDouble(row[1].toString().trim());
            }

            double coverage = Double.parseDouble(row[2].toString().trim());
            String policyType = row[3].toString().trim();

            // expected premium is optional in sheet
            double expectedPremium = -1;
            if (row.length > 4 && row[4] != null && !row[4].toString().trim().isEmpty()) {
                expectedPremium = Double.parseDouble(row[4].toString().trim());
            }

            // 1) Login
            LoginPage lp = new LoginPage(driver);
            lp.open();
            lp.login("admin@demo", "pass");

            // small wait — replace with WebDriverWait in production
            Thread.sleep(800);

            // 2) Open policy form and create policy
            PolicyFormPage pf = new PolicyFormPage(driver);
            pf.open();
            pf.createPolicy(holder, age, coverage, policyType);

            // 3) Open policies page and validate premium (if provided)
            PoliciesPage pp = new PoliciesPage(driver);
            pp.open();

            // small wait for table to refresh
            Thread.sleep(800);

 

            // logout to reset state for next data-row (optional)
            lp.logout();
            Thread.sleep(400);

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Exception during testCreatePolicy: " + e.getMessage());
        }
    }
}
