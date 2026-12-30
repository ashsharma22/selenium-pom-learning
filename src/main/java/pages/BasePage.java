package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utils.ConfigReader;

/** Parent of all pages: common waits and actions. Only locators shared by all pages. */
public abstract class BasePage {

    private static final Duration TIMEOUT =
            Duration.ofSeconds(ConfigReader.getInt("timeout"));
    private static final By SPINNER = By.cssSelector(".ngx-spinner-overlay");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected final Logger log = LogManager.getLogger(getClass());   // ★ KEY LOGIC

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    protected WebElement waitForVisible(By locator) {
        log.debug("Waiting for {}", locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void type(By locator, String text) {
        WebElement field = waitForVisible(locator);      // ★ KEY LOGIC – wait, then act
        field.clear();
        field.sendKeys(text);
        log.info("Typed into {}", locator);      // never log the text: it can be a password
    }

    protected void click(By locator) {
        waitForSpinnerToGo();
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        new WebDriverWait(driver, TIMEOUT)
                .ignoring(ElementClickInterceptedException.class)   // ★ KEY LOGIC – covered? try again
                .until(browser -> {
                    browser.findElement(locator).click();
                    return true;
                });
        log.info("Clicked {}", locator);
    }

    protected void waitForSpinnerToGo() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(SPINNER));
    }

    public HeaderComponent header() {
        return new HeaderComponent(driver);      // ★ KEY LOGIC – created only when asked
    }

    protected boolean isVisible(By locator) {
        try {
            waitForVisible(locator);
            return true;
        } catch (TimeoutException e) {
            return false;                  // ★ KEY LOGIC – the test decides what this means
        }
    }
}