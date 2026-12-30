package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class OrdersPage extends BasePage{

    // Third column of every row in the orders table
    //private final By productNames = By.cssSelector("tbody tr td:nth-child(3)");
    private final By productNames=By.cssSelector("td:nth-of-type(2)");

    // First column of every row in the orders table
    private final By orderIds = By.cssSelector("tbody tr > :first-child");

    protected OrdersPage(WebDriver driver) {
        super(driver);
        waitForVisible(orderIds);
    }

    public List<String> getProductNames() {
        return driver.findElements(productNames).stream().map(WebElement::getText).toList();
    }

    public List<String> getOrderIds() {
        return driver.findElements(orderIds).stream()
                .map(WebElement::getText)
                .toList();
    }


}
