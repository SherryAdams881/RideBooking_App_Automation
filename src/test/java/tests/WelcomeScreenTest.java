package tests;

import core.BaseTestClass;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.WelcomeScreen;
 
import java.net.MalformedURLException;

public class WelcomeScreenTest extends BaseTestClass {
    private WelcomeScreen welcomeScreen;

    @BeforeClass
    public void setUpTest() throws MalformedURLException {
        setup();
        welcomeScreen = new WelcomeScreen(driver);
    }

    @Test
    public void testWelcomeScreenElements() {
        Assert.assertTrue(welcomeScreen.isAuthImageDisplayed(), "Auth Image is NOT displayed!");
        Assert.assertTrue(welcomeScreen.isContinueWithPhoneDisplayed(), "Continue with Phone button is NOT displayed!");
        Assert.assertTrue(welcomeScreen.isContinueWithGoogleDisplayed(), "Continue with Google button is NOT displayed!");
        System.out.println("Welcome Screen elements are displayed successfully!");
    }
    @Test
    public void testClickContinueWithPhone() {
        welcomeScreen.clickContinueWithPhone();
        System.out.println("Successfully navigated to the next screen!");
    }

    @AfterClass
    public void tearDownTest() {
        tearDown();
    }
}
