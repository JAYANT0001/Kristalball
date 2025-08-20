package com.jayant.automation.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Drinks extends BasePage {

    @FindBy(xpath = "//div[contains(text(),'Gin')]")
    private WebElement ginOption;

    @FindBy(xpath = "//div[text()='Continue without an account']")
    private WebElement continueWithoutSignInBtn;

    private final String expectedUrlPartOfAlcohaolType = "alcohol-types";
    private final String expectedUrlPartOfSpecificProdect = "products?alcoholType=";

    public Drinks(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void selectGin() {
        click(ginOption);
    }

    public void clickContinueWithoutSignIn() {
        click(continueWithoutSignInBtn);
    }

    public void waitUntilLoadedAlcoholType() {
        isUrlContains(expectedUrlPartOfAlcohaolType);
    }

    public boolean isAtAlcoholTypesPage() {
        return driver.getCurrentUrl().contains(expectedUrlPartOfAlcohaolType);
    }
}
