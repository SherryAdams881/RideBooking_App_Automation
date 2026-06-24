package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.By;
 
public class SplashScreenPage {
    private AppiumDriver<MobileElement> driver;

    private By splashLogo = By.id("sinet.startup.inDriver:id/splash_logo");

    // Constructor
    public SplashScreenPage(AppiumDriver<MobileElement> driver) {
        this.driver = driver;
    }

    // Method to verify if splash screen logo is displayed
    public boolean isSplashLogoDisplayed() {
        return driver.findElement(splashLogo).isDisplayed();
    }
}
