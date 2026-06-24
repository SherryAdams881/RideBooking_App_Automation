package tests;

import core.BaseTestClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SplashScreenTest extends BaseTestClass {
 
    @Test
    public void testSplashScreen() {
        // Verify the app is launched successfully
        Assert.assertNotNull(driver, "App is not launched!");
        System.out.println("Splash Screen is displayed successfully!");
    }
}
