package com.jayant.automation.Pages;

import com.jayant.automation.Utils.WaitUtils;
import org.openqa.selenium.*;

import java.time.Duration;

public class BasePage {
    public static WebDriver driver;
    private static final int DEFAULT_TIMEOUT = 15;
    protected WaitUtils waitUtils;

    public BasePage() {
    }

    public BasePage(WebDriver driver) {
        BasePage.driver = driver;
        this.waitUtils = new WaitUtils(driver);

    }

    protected void click(WebElement element) {
        waitUtils.waitForClickable(element).click();
    }

    protected void setText(WebElement element, String text) {
        WebElement visibleElement = waitUtils.waitForVisibility(element);
        visibleElement.clear();   
        visibleElement.sendKeys(text);
    }

    protected String getText(WebElement element) {
        return waitUtils.waitForVisibility(element).getText();
    }

    protected boolean isTextPresent(WebElement element, String text) {
        return waitUtils.waitForTextToBePresent(element, text);
    }

    protected boolean isUrlContains(String partialUrl) {
        return waitUtils.waitForUrlContains(partialUrl);
    }

    protected boolean isElementVisible(WebElement element) {
        try {
            waitUtils.waitForVisibility(element);
            return element.isDisplayed();
        } catch (TimeoutException | NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected boolean isElementVisible(By locator) {
        try {
            waitUtils.waitForVisibility(locator);
            return true;
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }
}
