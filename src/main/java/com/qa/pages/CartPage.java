package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    private final By cartItemNames = By.cssSelector(".cart_item .inventory_item_name");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getItemNames() {
        // wait until we are really on the cart page, not still on the inventory page
        wait.until(ExpectedConditions.urlContains("cart.html"));
        waitForVisible(cartItemNames);
        List<String> names = new ArrayList<>();
        for (WebElement e : driver.findElements(cartItemNames)) {
            names.add(e.getText());
        }
        return names;
    }

    public void clickCheckout() {
        click(checkoutButton);
    }
}