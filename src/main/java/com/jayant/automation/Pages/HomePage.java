package com.jayant.automation.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {
    private final String url = "https://smartpad-customer-feedback.vercel.app";

    @FindBy(xpath = "//div[contains(@role,'button')]")
    private WebElement getStartedBtn;

    public HomePage(WebDriver driver) {
    super(driver);
    PageFactory.initElements(driver, this);
}


    public void open() {
        driver.get(url);
    }

    public String title() {
        return driver.getTitle();
    }

    public void clickGetStarted() {
        click(getStartedBtn);  
    }
}
