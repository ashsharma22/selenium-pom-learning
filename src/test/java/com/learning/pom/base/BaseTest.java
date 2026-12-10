package com.learning.pom.base;

import com.learning.pom.constants.AppConstants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;
import java.util.Map;

/**
 * Parent of every test class.
 * Opens the browser before each test and closes it after.
 */
public class BaseTest {

    protected WebDriver driver;                          // 🔑 protected → child test classes can use it

    @BeforeMethod
    public void setUp() {
        driver = createDriver(AppConstants.BROWSER);     // 🖥️ open browser
        driver.manage().window().maximize();             // ↔️ full screen, so elements aren't hidden
        driver.get(AppConstants.BASE_URL);               // 🌐 open SauceDemo login page
        System.out.println("Application Opened");
    }

    @AfterMethod(alwaysRun = true)                       // ★ KEY LOGIC – alwaysRun: close browser even if the test fails
    public void tearDown() {
        if (driver != null) {
            System.out.println("Application Closed");
            driver.quit();                               // ❌ closes ALL windows + ends the driver process
        }
    }

    private WebDriver createDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                System.setProperty("webdriver.chrome.driver", AppConstants.CHROME_DRIVER_PATH);  // 🚗 use local exe
                System.out.println("Browser set to chrome");
                return new ChromeDriver(chromeOptions());
            case "edge":
                System.setProperty("webdriver.edge.driver", AppConstants.EDGE_DRIVER_PATH);
                return new EdgeDriver();
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);   // 🚫 fail fast on a typo
        }
    }

    // 🔕 Stops Chrome's "save password / password found in a data breach" popup,
    //    which appears after logging in with secret_sauce and blocks clicks
    private ChromeOptions chromeOptions() {
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);
        System.out.println("Chrome Options set");
        return options;
    }
}
