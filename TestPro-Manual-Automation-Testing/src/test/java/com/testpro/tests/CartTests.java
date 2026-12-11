package com.testpro.tests;

import com.testpro.base.BaseTest;
import com.testpro.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {
    @Test
    public void userCanAddProductToCart() {
        reportTest = extent.createTest("TC_AUTO_003 - Add product to cart");
        new LoginPage(driver).login("standard_user", "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        Assert.assertTrue(inventory.isLoaded(), "Inventory should load");
        inventory.addFirstItemToCart();
        Assert.assertEquals(inventory.getCartCount(), "1", "Cart badge should show one item");
        inventory.openCart();
        Assert.assertTrue(new CartPage(driver).hasItem(), "Cart should contain selected item");
    }
}
