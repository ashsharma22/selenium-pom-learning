package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/** Cart page: read the products in the cart, go to checkout. */
public class CartPage extends BasePage {

    // Locators
    private final By cartItems = By.cssSelector(".cartSection h3");
    private final By checkoutButton = By.xpath("//button[text()='Checkout']");

    public CartPage(WebDriver driver) {
        super(driver);
        waitForVisible(cartItems);         // page is ready
    }

    // Actions
    public List<String> getProductNames() {
        return driver.findElements(cartItems).stream()
                .map(WebElement::getText)  // ★ KEY LOGIC – return text, not elements
                .toList();
    }

    public CheckoutPage checkout() {
        click(checkoutButton);
        return new CheckoutPage(driver);
    }
}