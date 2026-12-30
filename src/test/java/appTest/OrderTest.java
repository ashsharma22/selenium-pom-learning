package appTest;

import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;

import java.util.List;

/** Places an order from login to confirmation. */
public class OrderTest extends BaseTest {

    @Test
    public void verifyOrderIsPlaced() {

        String productName = "ZARA COAT 3";
        ProductsPage productsPage = loginAsDefaultUser();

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

        OrdersPage ordersPage = confirmationPage.header().goToOrders();
        List<String> orderedProducts = ordersPage.getProductNames();
        Assert.assertTrue(orderedProducts.contains(productName),
                productName + " is not in orders. Found: " + orderedProducts);
    }
}