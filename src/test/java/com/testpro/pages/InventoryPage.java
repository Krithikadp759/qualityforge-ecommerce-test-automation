package com.testpro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private final WebDriver driver;
    public InventoryPage(WebDriver driver) { this.driver = driver; }
    public boolean isLoaded() { return driver.findElements(By.className("inventory_list")).size() > 0; }
    public void addFirstItemToCart() { driver.findElement(By.cssSelector(".inventory_item button")).click(); }
    public void openCart() { driver.findElement(By.className("shopping_cart_link")).click(); }
    public String getCartCount() { return driver.findElement(By.className("shopping_cart_badge")).getText(); }
}
