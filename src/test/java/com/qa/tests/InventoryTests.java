package com.qa.tests;

import com.qa.framework.config.ConfigReader;
import com.qa.pages.InventoryPage;
import com.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTests extends BaseTest {

    private InventoryPage loginAndOpenInventory() {
        new LoginPage(driver()).login(ConfigReader.get("username"), ConfigReader.get("password"));
        return new InventoryPage(driver());
    }

    @Test(description = "Adding one product updates the cart badge to 1")
    public void addSingleProduct() {
        InventoryPage inventory = loginAndOpenInventory();
        inventory.addProductToCart("Sauce Labs Backpack");
        Assert.assertEquals(inventory.getCartCount(), 1);
    }

    @Test(description = "Adding two products updates the cart badge to 2")
    public void addMultipleProducts() {
        InventoryPage inventory = loginAndOpenInventory();
        inventory.addProductToCart("Sauce Labs Backpack");
        inventory.addProductToCart("Sauce Labs Bike Light");
        Assert.assertEquals(inventory.getCartCount(), 2);
    }

    @Test(description = "Sorting by price low to high orders products correctly")
    public void sortPriceLowToHigh() {
        InventoryPage inventory = loginAndOpenInventory();
        inventory.sortBy("lohi");
        List<Double> actual = inventory.getPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected, "Prices are not sorted low to high");
    }
}
