package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Header menu shown on every page after login. */
public class HeaderComponent extends BasePage {

    private final By cartButton = By.cssSelector("[routerlink*='cart']");
    private final By signOutButton =
            By.xpath("//button[contains(normalize-space(),'Sign Out')]");
    private final By ordersButton = By.cssSelector("[routerlink*='myorders']");

    public HeaderComponent(WebDriver driver) {
        super(driver);
    }

    public CartPage goToCart() {
        click(cartButton);
        return new CartPage(driver);
    }

    public LoginPage signOut() {
        click(signOutButton);
        return new LoginPage(driver);
    }

    public OrdersPage goToOrders() {
        click(ordersButton);
        return new OrdersPage(driver);
    }
}