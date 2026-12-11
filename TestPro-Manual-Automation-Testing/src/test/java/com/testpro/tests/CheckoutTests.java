package com.testpro.tests;

import com.testpro.base.BaseTest;
import com.testpro.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {
    @Test
    public void userCanCompleteCheckout() {
        reportTest = extent.createTest("TC_AUTO_004 - Complete checkout");
        new LoginPage(driver).login("standard_user", "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addFirstItemToCart();
        inventory.openCart();
        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.hasItem(), "Cart should contain one item");
        cart.checkout();
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.enterCustomerDetails("Test", "User", "560001");
        checkout.finishOrder();
        Assert.assertEquals(checkout.confirmation(), "Thank you for your order!");
    }
}
