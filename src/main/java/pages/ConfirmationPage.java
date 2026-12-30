package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

/** Confirmation page: read the message after the order is placed. */
public class ConfirmationPage extends BasePage {

    private final By message = By.cssSelector(".hero-primary");
    private static final Pattern ORDER_ID = Pattern.compile("[0-9a-f]{24}");
    private final By pageBody = By.tagName("body");


    public ConfirmationPage(WebDriver driver) {
        super(driver);
        waitForVisible(message);           // page is ready
    }

    public String getMessage() {
        return waitForVisible(message).getText();   // ★ KEY LOGIC – return text, test decides
    }

    public List<String> getOrderIds() {
        String text = waitForVisible(pageBody).getText();
        return ORDER_ID.matcher(text).results()     // ★ KEY LOGIC – every match in the text
                .map(MatchResult::group)
                .toList();
    }
}