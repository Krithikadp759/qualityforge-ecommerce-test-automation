package com.testpro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private final WebDriver driver;
    public CartPage(WebDriver driver) { this.driver = driver; }
    public boolean hasItem() { return driver.findElements(By.className("cart_item")).size() == 1; }
    public void checkout() { driver.findElement(By.id("checkout")).click(); }
}
