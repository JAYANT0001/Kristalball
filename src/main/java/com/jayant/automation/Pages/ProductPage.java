package com.jayant.automation.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage extends BasePage {

    private final String expectedUrlPartOfSpecificProduct = "products?alcoholType=";

    @FindBy(xpath = "(//h2[text()='Amrut Nilgiris Indian Dry'])[1]")
    private WebElement firstProduct;

    @FindBy(xpath = "//button[text()='Yes']")
    private WebElement yesBtn;

    @FindBy(xpath = "//button[text()='No']")
    private WebElement noBtn;

    public ProductPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void selectFirstProduct() {
        click(firstProduct);
    }

    public void waitUntilLoadedSpecificProduct() {
        isUrlContains(expectedUrlPartOfSpecificProduct);
    }

    public boolean isAtProductPage() {
        return driver.getCurrentUrl().contains(expectedUrlPartOfSpecificProduct);
    }

    public void handleAgePopupIfPresent(boolean is21) {
        if (isElementVisible(yesBtn)) {
            if (is21) {
                click(yesBtn);
            } else {
                click(noBtn);
            }
        }
    }

}
