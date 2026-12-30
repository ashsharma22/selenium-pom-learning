package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Header menu shown on every page after login. */
public class HeaderComponent extends BasePage {

    private final By cartButton = By.cssSelector("[routerlink*='cart']");

    public HeaderComponent(WebDriver driver) {
        super(driver);
    }

    public CartPage goToCart() {
        click(cartButton);
        return new CartPage(driver);
    }
}