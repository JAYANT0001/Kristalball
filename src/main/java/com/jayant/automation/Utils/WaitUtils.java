package com.jayant.automation.Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private WebDriver driver;
    private static final int DEFAULT_TIMEOUT = 15; // seconds

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
    }

    private WebDriverWait getWait(int timeout) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    // ===== Common Wait Methods =====

    /** Wait until element located by locator is visible */
    public WebElement waitForVisibility(By locator) {
        return getWait(DEFAULT_TIMEOUT).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Wait until given WebElement is visible */
    public WebElement waitForVisibility(WebElement element) {
        return getWait(DEFAULT_TIMEOUT).until(ExpectedConditions.visibilityOf(element));
    }

    /** Wait until element located by locator is clickable */
    public WebElement waitForClickable(By locator) {
        return getWait(DEFAULT_TIMEOUT).until(ExpectedConditions.elementToBeClickable(locator));
    }

    /** Wait until given WebElement is clickable */
    public WebElement waitForClickable(WebElement element) {
        return getWait(DEFAULT_TIMEOUT).until(ExpectedConditions.elementToBeClickable(element));
    }

    /** Wait until element is invisible */
    public void waitForInvisibility(By locator) {
        getWait(DEFAULT_TIMEOUT).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /** Wait until URL contains partial text */
    public boolean waitForUrlContains(String partialUrl) {
        return getWait(DEFAULT_TIMEOUT).until(ExpectedConditions.urlContains(partialUrl));
    }

    /** Wait until element has specific text */
    public boolean waitForTextToBePresent(WebElement element, String text) {
        return getWait(DEFAULT_TIMEOUT).until(ExpectedConditions.textToBePresentInElement(element, text));
    }

}
