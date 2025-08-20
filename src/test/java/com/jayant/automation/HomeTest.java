package com.jayant.automation;

import com.jayant.automation.Pages.HomePage;
import com.jayant.automation.Utils.Logger;
import com.jayant.automation.Utils.WebLauncher;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;

public class HomeTest extends BaseTest {


    @Test
    public void testHomePage() {
        Logger.info("Starting Home page test");
        try {
            HomePage h = new HomePage(driver);
            h.open();
            Assert.assertNotNull(h.title());
            Assert.assertTrue(h.title().length() > 0);
            Assert.assertTrue(h.title().contains("Feedback"), "Expected title to contain 'Feedback'");
        } catch (Exception e) {
            Logger.error("Error during home page test", e);
            throw e;
        }
    }

   
}
