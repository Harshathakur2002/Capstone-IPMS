package com.ipms.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ipms.base.BaseTest;
import com.ipms.pages.LoginPage;
import com.ipms.utils.ExcelUtils;
 class LoginTests extends BaseTest {

    @Test
    public void runAllLoginsFromExcel() {
        // Read Excel: file path + sheet name
        Object[][] rows = ExcelUtils.readSheet("src/test/java/resources/login.xlsx", "Logins");

        if (rows == null || rows.length == 0) {
            System.out.println("⚠️ No login data found in Excel.");
            return;
        }

        System.out.println("Excel rows loaded: " + rows.length);
        System.out.println("First row: " + java.util.Arrays.toString(rows[0]));

        // Loop through all rows and run login test for each
        for (int i = 0; i < rows.length; i++) {
            Object[] row = rows[i];
            if (row == null || row.length < 2) {
                System.out.println("Skipping invalid row " + i);
                continue;
            }

            String username = row[0].toString();
            String password = row[1].toString();

            System.out.println("🔹 Running login #" + (i + 1) + " with user=" + username);

            try {
                LoginPage login = new LoginPage(driver);
                login.open();
                login.login(username, password);

                // Simple wait (replace with WebDriverWait in real tests)
                Thread.sleep(1000);

                String current = driver.getCurrentUrl();
                if (current.contains("/policies") || current.equals("http://localhost:5173/")) {
                    System.out.println("✅ Login succeeded for: " + username);

                    // logout
                    login.logout();
                    Thread.sleep(500);
                    Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                            "Expected to be back on login page after logout");
                    System.out.println("✅ Logout succeeded for: " + username);
                } else {
                    System.out.println("❌ Login failed for: " + username);
                }
            } catch (Exception e) {
                System.err.println("⚠️ Error for " + username + ": " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
