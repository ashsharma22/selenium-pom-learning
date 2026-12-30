package appTest;

import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.ConfirmationPage;
import pages.LoginPage;
import pages.ProductsPage;

import java.util.List;

/** Places an order from login to confirmation. */
public class OrderTest extends BaseTest {

    @Test
    public void verifyOrderIsPlaced() {

        // everything below stays the same
        String productName = "ZARA COAT 3";
        String password = System.getenv("APP_PASSWORD");
        Assert.assertNotNull(password, "Set the environment variable APP_PASSWORD");

        ProductsPage productsPage = loginPage.login("ashsharma22@gmail.com", password);

        productsPage.addToCart(productName);
        CartPage cartPage = productsPage.header().goToCart();
        List<String> cartProducts = cartPage.getProductNames();
        Assert.assertTrue(cartProducts.contains(productName),
                productName + " is not in the cart. Found: " + cartProducts);

        CheckoutPage checkoutPage = cartPage.checkout();
        checkoutPage.selectCountry("India");
        ConfirmationPage confirmationPage = checkoutPage.placeOrder();

        String message = confirmationPage.getMessage();
        Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."),
                "Wrong message: " + message);
    }

}