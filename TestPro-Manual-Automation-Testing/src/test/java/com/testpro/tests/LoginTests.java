package com.testpro.tests;

import com.testpro.base.BaseTest;
import com.testpro.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {
    @Test
    public void validUserCanLogin() {
        reportTest = extent.createTest("TC_AUTO_001 - Valid login");
        new LoginPage(driver).login("standard_user", "secret_sauce");
        Assert.assertTrue(new InventoryPage(driver).isLoaded(), "Inventory page should be displayed");
    }

    @Test
    public void invalidPasswordShowsError() {
        reportTest = extent.createTest("TC_AUTO_002 - Invalid password");
        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "wrong_password");
        Assert.assertTrue(login.getErrorMessage().contains("Username and password do not match"),
                "Expected invalid credentials error");
    }
}
