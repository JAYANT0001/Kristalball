package com.jayant.automation.Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WebLauncher {
    private static WebLauncher instance = null;
    private static WebDriver driver;

    // Private constructor to prevent instantiation
    private WebLauncher() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
    }

    // Get singleton instance of WebLauncher
    public static WebLauncher getInstance() {
        if (instance == null) {
            instance = new WebLauncher();
        }
        return instance;
    }

    // Get WebDriver instance
    public WebDriver getDriver() {
        return driver;
    }

    // Quit browser and reset instance
    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
            instance = null;
        }
    }
}
