package com.jayant.automation.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Feedback extends BasePage {

    @FindBy(xpath = "//p[@class='text-white']")
    private WebElement shareFeedbactBtn;

    @FindBy(xpath = "//input[@placeholder='Type your name here...']")
    private WebElement nameInput;

    @FindBy(xpath = "//input[@placeholder='Type your email here...']")
    private WebElement emailInput;

    @FindBy(xpath = "//div[contains(@class,'w-[100vw] h-[100vh] flex justify-center items-center flex-col')]//div[@class='mt-[16px]']//div[5]/p")
    private WebElement emojiButton;

    @FindBy(xpath = "//textarea[contains(@placeholder,'Type your comments here...')]")
    private WebElement feedbackTextArea;

    @FindBy(xpath = "//div[@role='button']")
    private WebElement submitButton;

    @FindBy(xpath = "//div[contains(@class,'error') or contains(text(),'required')]")
    private WebElement validationMessage;

    @FindBy(xpath = "(//div[@class='feedback-item'])[last()]")
    private WebElement latestFeedback;

    @FindBy(xpath = "//div[text()='Thankyou!']")
    private WebElement successMessage;

    public Feedback(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);

    }

    public void shareFeedback(String name, String email, String feedback) {
        click(shareFeedbactBtn);
        isElementVisible(nameInput);
        setText(nameInput, name);
        setText(emailInput, email);
        click(emojiButton);
        isElementVisible(feedbackTextArea);
        setText(feedbackTextArea, feedback);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public boolean isValidationMessageDisplayed() {
        return validationMessage.isDisplayed();
    }

    public String getValidationMessage() {
        return getText(validationMessage);
    }

    public boolean verifyThankYouMessageDisplayed() {
        isElementVisible(successMessage);
        return successMessage.isDisplayed();
    }
}
