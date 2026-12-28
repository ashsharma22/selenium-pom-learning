package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Checkout page: choose the country and place the order. */
public class CheckoutPage extends BasePage {

    // Locators
    private final By countryInput =
            By.cssSelector("[placeholder*='Select Country']");
    private final By placeOrderButton = By.cssSelector(".action__submit");

    public CheckoutPage(WebDriver driver) {
        super(driver);
        waitForVisible(countryInput);      // page is ready
    }

    // Actions
    public void selectCountry(String country) {
        type(countryInput, country);
        click(countryOption(country));
    }

    public ConfirmationPage placeOrder() {
        click(placeOrderButton);
        return new ConfirmationPage(driver);
    }
    // ★ KEY LOGIC – locator built from the country name
    private By countryOption(String country) {
        return By.xpath("//*[contains(@class,'ta-item')]"
                + "[normalize-space()='" + country + "']");
    }
}