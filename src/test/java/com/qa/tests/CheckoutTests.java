package com.qa.tests;

import com.qa.framework.config.ConfigReader;
import com.qa.framework.utils.ExcelUtils;
import com.qa.pages.CartPage;
import com.qa.pages.CheckoutPage;
import com.qa.pages.InventoryPage;
import com.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Collections;

public class CheckoutTests extends BaseTest {

    /** Data comes from the "Checkout" sheet of CheckoutData.xlsx */
    @DataProvider(name = "checkoutData")
    public Object[][] checkoutData() {
        return ExcelUtils.readSheet(ConfigReader.get("testdata.path"), "Checkout");
    }

    @Test(dataProvider = "checkoutData", description = "End-to-end checkout driven by Excel data")
    public void checkoutFlow(String firstName, String lastName, String postalCode, String expected) {
        new LoginPage(driver()).login(ConfigReader.get("username"), ConfigReader.get("password"));

        InventoryPage inventory = new InventoryPage(driver());
        inventory.addProductToCart("Sauce Labs Backpack");
        inventory.openCart();

        CartPage cart = new CartPage(driver());
        Assert.assertEquals(cart.getItemNames(), Collections.singletonList("Sauce Labs Backpack"));
        cart.clickCheckout();

        CheckoutPage checkout = new CheckoutPage(driver());
        checkout.enterDetails(firstName, lastName, postalCode);
        checkout.clickContinue();

        if (expected.startsWith("Error")) {
            Assert.assertEquals(checkout.getErrorMessage(), expected);
        } else {
            checkout.clickFinish();
            Assert.assertEquals(checkout.getConfirmationMessage(), expected);
        }
    }
}
