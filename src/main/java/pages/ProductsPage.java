package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Products page: find a product, add it to the cart, open the cart. */
public class ProductsPage extends BasePage {

    // Whole page
    private final By productCards = By.cssSelector(".mb-3");
    private final By toast = By.id("toast-container");
    private final By cartButton = By.cssSelector("[routerlink*='cart']");

    // Inside one product card
    private final By productName = By.cssSelector("b");
    private final By addToCartButton = By.cssSelector("button:last-of-type");

    public ProductsPage(WebDriver driver) {
        super(driver);
        waitForVisible(productCards);      // ★ KEY LOGIC – page is ready
    }

    // Actions
    public void addToCart(String name) {
        waitForSpinnerToGo();
        findCard(name).findElement(addToCartButton).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                toast, "Added To Cart"));
        log.info("Added to cart: {}", name);
    }

    public CartPage goToCart() {
        click(cartButton);
        return new CartPage(driver);
    }

    private WebElement findCard(String name) {
        return driver.findElements(productCards).stream()
                .filter(card -> card.findElement(productName)
                        .getText().contains(name))          // ★ KEY LOGIC – look inside the card
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(
                        "Product not found: " + name));
    }
}