package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

/** Creates the browser. The only class that knows ChromeDriver and EdgeDriver. */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create(String browser) {
        return switch (browser.toLowerCase()) {          // ★ KEY LOGIC
            case "chrome" -> new ChromeDriver();
            case "edge" -> new EdgeDriver();
            default -> throw new IllegalArgumentException(
                    "Unknown browser: " + browser + ". Use chrome or edge.");
        };
    }
}