package com.learning.pom.tests;

import com.learning.pom.base.BaseTest;
import com.learning.pom.constants.AppConstants;
import com.learning.pom.pages.LoginPage;
import com.learning.pom.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyValidLoginOpensProductsPage() throws InterruptedException {
        // Arrange
        LoginPage loginPage = new LoginPage(driver);

        // Act
        ProductsPage productsPage = loginPage.loginAs(AppConstants.STANDARD_USER, AppConstants.PASSWORD);

        // Assert
        Assert.assertEquals(productsPage.getTitle(), "Products", "Title after login");
        Assert.assertTrue(productsPage.getCurrentUrl().contains("inventory.html"), "URL after login");
    }

    @Test
    public void verifyLockedOutUserSeesError() throws InterruptedException {
        // Arrange
        LoginPage loginPage = new LoginPage(driver);

        // Act
        loginPage.attemptLogin(AppConstants.LOCKED_OUT_USER, AppConstants.PASSWORD);

        // Assert
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error is shown");
        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.", "Error text");
    }
}
