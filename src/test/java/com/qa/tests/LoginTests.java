package com.qa.tests;

import com.qa.pages.InventoryPage;
import com.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                // username, password, expected ("success" or the error text)
                {"standard_user", "secret_sauce", "success"},
                {"locked_out_user", "secret_sauce", "Epic sadface: Sorry, this user has been locked out."},
                {"standard_user", "wrong_password", "Epic sadface: Username and password do not match any user in this service"},
                {"", "secret_sauce", "Epic sadface: Username is required"},
                {"standard_user", "", "Epic sadface: Password is required"}
        };
    }

    @Test(dataProvider = "loginData", description = "Login with valid and invalid credentials")
    public void loginTest(String username, String password, String expected) {
        LoginPage login = new LoginPage(driver());
        login.login(username, password);

        if (expected.equals("success")) {
            Assert.assertEquals(new InventoryPage(driver()).getTitle(), "Products");
        } else {
            Assert.assertEquals(login.getErrorMessage(), expected);
        }
    }
}
