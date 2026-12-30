package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;

/** Login page: locators and actions only, no assertions. */
public class LoginPage extends BasePage {

    // Locators
    private final By emailInput = By.id("userEmail");
    private final By passwordInput = By.id("userPassword");
    private final By loginButton = By.id("login");

    public LoginPage(WebDriver driver) {
        super(driver);                     // ★ KEY LOGIC – BasePage stores the driver
    }

    // Actions
    public void open() {
        driver.get(ConfigReader.get("url"));
        log.info("Opened login page");
    }

    public ProductsPage login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
        return new ProductsPage(driver);      // ★ KEY LOGIC – login takes us to products
    }

    public boolean isOpen() {
        return isVisible(loginButton);
    }
}