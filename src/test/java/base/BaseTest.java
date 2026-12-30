package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;
import org.testng.Assert;
import pages.ProductsPage;

/** Parent of all tests: opens the app before each test, closes the browser after. */
public abstract class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.create(ConfigReader.get("browser"));   // was: new ChromeDriver()
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);     // ★ KEY LOGIC – browser first, then page
        loginPage.open();
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected ProductsPage loginAsDefaultUser() {
        String password = System.getenv("APP_PASSWORD");
        Assert.assertNotNull(password, "Set the environment variable APP_PASSWORD");
        return loginPage.login(ConfigReader.get("email"), password);
    }
}