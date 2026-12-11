package com.learning.pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // 🔍 Locators: private final By, only this class knows them
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton   = By.name("login-button");
    private final By errorMessage  = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // 🧱 Small actions, one per element
    public void enterUsername(String username) {
        type(usernameInput, username);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    // ✅ Valid login → app moves to Products
    public ProductsPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new ProductsPage(driver);                 // ★ KEY LOGIC – return the page the app lands on
    }

    // ❌ Invalid login → app stays on Login
    public LoginPage attemptLogin(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return this;                                     // 🔁 same page, so return this object
    }

    // 📖 Return values only; the test decides pass/fail
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }
}
