package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Confirmation page: read the message after the order is placed. */
public class ConfirmationPage extends BasePage {

    private final By message = By.cssSelector(".hero-primary");

    public ConfirmationPage(WebDriver driver) {
        super(driver);
        waitForVisible(message);           // page is ready
    }

    public String getMessage() {
        return waitForVisible(message).getText();   // ★ KEY LOGIC – return text, test decides
    }
}