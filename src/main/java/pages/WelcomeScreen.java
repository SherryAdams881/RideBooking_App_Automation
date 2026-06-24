package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
 
public class WelcomeScreen {
    private AppiumDriver driver;

    private final By authImage = By.id("sinet.startup.inDriver:id/authorization_page_intro_image_view");
    private final By continueWithPhone = By.id("sinet.startup.inDriver:id/authorization_welcome_phone_button");
    private final By continueWithGoogle = By.id("sinet.startup.inDriver:id/authorization_welcome_google_button");

    public WelcomeScreen(AppiumDriver driver) {
        this.driver = driver;
    }

    public boolean isAuthImageDisplayed() {
        WebElement element = driver.findElement(authImage);
        return element.isDisplayed();
    }

    public boolean isContinueWithPhoneDisplayed() {
        WebElement element = driver.findElement(continueWithPhone);
        return element.isDisplayed();
    }

    public boolean isContinueWithGoogleDisplayed() {
        WebElement element = driver.findElement(continueWithGoogle);
        return element.isDisplayed();
    }

    public void clickContinueWithPhone() {
        WebElement phoneButton = driver.findElement(continueWithPhone);
        phoneButton.click();
        System.out.println("Clicked on 'Continue with Phone' button!");
    }
}
