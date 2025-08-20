package com.jayant.automation;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.jayant.automation.Pages.Drinks;
import com.jayant.automation.Pages.Feedback;
import com.jayant.automation.Pages.HomePage;
import com.jayant.automation.Pages.ProductPage;
import com.jayant.automation.Utils.Logger;
import com.jayant.automation.Utils.WebLauncher;

public class FeedbackTest  extends BaseTest {


    @Test(priority = 4)
    public void submitValidFeedback_shouldPass() {
        HomePage homePage = new HomePage(driver);
        Drinks alcoholTypesPage = new Drinks(driver);
        ProductPage productPage = new ProductPage(driver);
        Feedback feedbackPage = new Feedback(driver);

        homePage.open();
        homePage.clickGetStarted();
        alcoholTypesPage.selectGin();
        alcoholTypesPage.clickContinueWithoutSignIn();

        // handle optional age popup here
        productPage.handleAgePopupIfPresent(true);

        productPage.selectFirstProduct();
        feedbackPage.shareFeedback("Jayant", "ABC@gmail.com", "Excellent gin, smooth taste!");
        feedbackPage.clickSubmit();

        Assert.assertTrue(
                feedbackPage.verifyThankYouMessageDisplayed(),
                "Thank you message should be displayed after submitting feedback"
        );
    }

}
