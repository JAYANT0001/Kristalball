package com.jayant.automation;


import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.jayant.automation.Pages.Drinks;
import com.jayant.automation.Pages.Feedback;
import com.jayant.automation.Pages.HomePage;
import com.jayant.automation.Pages.ProductPage;
import com.jayant.automation.Utils.Logger;
import com.jayant.automation.Utils.Screenshot;

import io.github.bonigarcia.wdm.WebDriverManager;


public class DrinksTest extends BaseTest {
    

    @Test(priority = 2)
    public void verifyAlcoholTypesNavigation_shouldPass() {

        HomePage homePage = new HomePage(driver);
        Drinks alcoholTypesPage = new Drinks(driver);
        ProductPage productPage = new ProductPage(driver);
        Feedback feedbackPage = new Feedback(driver);

        homePage.open();
        homePage.clickGetStarted();

        alcoholTypesPage.waitUntilLoadedAlcoholType();

        Assert.assertTrue(alcoholTypesPage.isAtAlcoholTypesPage(),
                "User should be redirected to alcohol types page");
    }

    @Test(priority = 3)
    public void continueWithoutSignIn_shouldPass() {

        HomePage homePage = new HomePage(driver);
        Drinks alcoholTypesPage = new Drinks(driver);
        ProductPage productPage = new ProductPage(driver);
        Feedback feedbackPage = new Feedback(driver);

        homePage.open();
        homePage.clickGetStarted();
        alcoholTypesPage.selectGin();
        alcoholTypesPage.clickContinueWithoutSignIn();
        productPage.waitUntilLoadedSpecificProduct();

        Assert.assertTrue(driver.getCurrentUrl().contains("products?alcoholType="),
                "User should reach gin product listing page after continuing without sign in");
    }

   
    
}
