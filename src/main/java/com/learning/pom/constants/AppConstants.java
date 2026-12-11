package com.learning.pom.constants;

/**
 * Holds fixed values used across the framework:
 * app URL, users, password, browser, driver paths and wait time.
 */
public final class AppConstants {                       // 🔒 final → no class can extend it

    private AppConstants() {                             // 🚫 private constructor → nobody can do new AppConstants()
    }

    // 🌐 Application
    public static final String BASE_URL = "https://www.saucedemo.com/";

    // 👤 Users (SauceDemo shows these on its login page)
    public static final String STANDARD_USER   = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String PASSWORD        = "secret_sauce";

    // 🖥️ Browser: "chrome" or "edge"
    public static final String BROWSER = "chrome";

    // 🚗 Local driver paths (Selenium Manager is skipped when these are set)
    public static final String CHROME_DRIVER_PATH = "C:\\webdrivers\\chromedriver.exe";
    public static final String EDGE_DRIVER_PATH   = "C:\\webdrivers\\msedgedriver.exe";

    // ⏱️ Waits (seconds)
    public static final int EXPLICIT_WAIT = 20;
}
