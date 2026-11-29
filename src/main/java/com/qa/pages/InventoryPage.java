package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {

    private final By pageTitle = By.className("title");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By itemPrices = By.className("inventory_item_price");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return getText(pageTitle);
    }

    /** "Sauce Labs Backpack" -> button with data-test "add-to-cart-sauce-labs-backpack" */
    public void addProductToCart(String productName) {
        String id = productName.toLowerCase().replace(" ", "-");
        click(By.cssSelector("[data-test='add-to-cart-" + id + "']"));
    }

    public int getCartCount() {
        List<WebElement> badge = driver.findElements(cartBadge);
        return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText());
    }

    public void openCart() {
        click(cartLink);
    }

    public void sortBy(String value) {
        new Select(waitForVisible(sortDropdown)).selectByValue(value);
    }

    public List<Double> getPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement e : driver.findElements(itemPrices)) {
            prices.add(Double.parseDouble(e.getText().replace("$", "")));
        }
        return prices;
    }
}
