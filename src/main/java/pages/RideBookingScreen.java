package pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.concurrent.TimeUnit;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.ElementOption;

 

public class RideBookingScreen {
    private AndroidDriver driver;
    private WebDriverWait wait;


    // Locators
    private By rideAc = By.xpath("(//android.view.View[@resource-id='sinet.startup.inDriver:id/order_type_container_root'])[1]");
    private By rideMini = By.xpath("(//android.view.View[@resource-id='sinet.startup.inDriver:id/order_type_container_root'])[2]");
    private By currentLocation = By.id("sinet.startup.inDriver:id/departureInputTextView");
    private By destination = By.id("sinet.startup.inDriver:id/destinationsInputTextView");
    private By offerYourFare = By.id("sinet.startup.inDriver:id/form_input_background");
    private By findDriverButton = By.xpath("//android.widget.TextView[@content-desc='Find a driver']");

    //Enter your route tab
    private By enterYourRouteHeading = By.id("sinet.startup.inDriver:id/sheet_title");
    private By fromField = By.id("sinet.startup.inDriver:id/address_edittext_from");
    private By toField = By.id("sinet.startup.inDriver:id/address_edittext_to");
    private By recentCurrentLocation = By.xpath("//androidx.recyclerview.widget.RecyclerView[@resource-id='sinet.startup.inDriver:id/address_recyclerview_results']/android.view.ViewGroup[2]");
    private By recentDestination = By.xpath("//androidx.recyclerview.widget.RecyclerView[@resource-id='sinet.startup.inDriver:id/address_recyclerview_results']/android.view.ViewGroup[3]");
    private By autoAcceptOffer = By.id("sinet.startup.inDriver:id/form_layout_autoaccept_cell_layout");

    //offer your fare tab
    private By offerYourFareHeading = By.id("sinet.startup.inDriver:id/set_price_title");
    private By setFareField = By.id("sinet.startup.inDriver:id/set_price_edittext_focus_field");
    private By selectPaymentMethod = By.id("sinet.startup.inDriver:id/set_price_payment_method");
    private By doneButton = By.id("sinet.startup.inDriver:id/set_price_done_button");
    private By promoCode = By.id("sinet.startup.inDriver:id/set_price_activate_promocode");
    private By recommendedFare = By.id("sinet.startup.inDriver:id/set_price_hint_textview");
    private By editFareText = By.id("sinet.startup.inDriver:id/set_price_edittext");
    private By firstPaymentMethod = By.xpath("(//android.view.ViewGroup[@resource-id='sinet.startup.inDriver:id/common_payment_method_item_root'])[1]");

    private By autoAcceptOfferToggle = By.id("sinet.startup.inDriver:id/passenger_autoaccept_widget_cell_switch");

    //creating a ride
    private By lookingForDriverMessage = By.xpath("(//android.view.View[@resource-id='sinet.startup.inDriver:id/price_flow'])[3]");
    private By pinpointIcon = By.xpath("(//android.view.View[@resource-id='sinet.startup.inDriver:id/price_flow'])[3]");
    private By driverOfferCard = By.id("sinet.startup.inDriver:id/passenger_radar_item_bid_cardview");
    private By driverOfferPrice = By.xpath("(//android.view.View[@resource-id='sinet.startup.inDriver:id/price_flow'])[1]");
    private By declineOfferButton = By.xpath("(//android.widget.Button[@resource-id='sinet.startup.inDriver:id/declineButton'])[1]");
    private By acceptOfferButton = By.id("sinet.startup.inDriver:id/acceptButton");

    private By arrivalTime = By.id("sinet.startup.inDriver:id/passenger_ride_info_textview_status");
    private By driverCarInfo = By.id("sinet.startup.inDriver:id/passenger_ride_info_textview_car_model");
    private By contactDriverButton = By.id("sinet.startup.inDriver:id/passenger_ride_info_loading_button_contact_driver");
    private By safetyButton = By.id("sinet.startup.inDriver:id/passenger_ride_info_loading_button_driver_safety");

    // Constructor
    public RideBookingScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 10, TimeUnit.SECONDS.ordinal());  // 10 sec wait

    }

    // Methods to interact with elements
    public boolean isRideAcDisplayed() {
        return driver.findElement(rideAc).isDisplayed();
    }

    public boolean isRideMiniDisplayed() {
        return driver.findElement(rideMini).isDisplayed();
    }

    public boolean isCurrentLocationDisplayed() {
        return driver.findElement(currentLocation).isDisplayed();
    }

    public boolean isDestinationDisplayed() {
        return driver.findElement(destination).isDisplayed();
    }

    public boolean isOfferYourFareDisplayed() {
        return driver.findElement(offerYourFare).isDisplayed();
    }

    public boolean isFindDriverButtonDisplayed() {
        return driver.findElement(findDriverButton).isDisplayed();
    }

    private WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void clickCurrentLocation() {
        waitForElement(currentLocation).click();
    }

    public boolean isEnterYourRouteDisplayed() {
        return waitForElement(enterYourRouteHeading).isDisplayed();
    }

    public boolean isFromFieldDisplayed() {
        return waitForElement(fromField).isDisplayed();
    }

    public boolean isToFieldDisplayed() {
        return waitForElement(toField).isDisplayed();
    }

    public boolean isRecentCurrentLocationDisplayed() {
        return waitForElement(recentCurrentLocation).isDisplayed();
    }

    public void selectCurrentLocation() {
        waitForElement(recentCurrentLocation).click();
    }

    public boolean isRecentDestinationDisplayed() {
        return waitForElement(recentDestination).isDisplayed();
    }

    public void selectRecentDestination() {
        waitForElement(recentDestination).click();
    }

    public boolean isAutoAcceptOfferDisplayed() {
        return waitForElement(autoAcceptOffer).isDisplayed();
    }

    public void clickOfferYourFare() {
        waitForElement(offerYourFare).click();
    }

    public boolean isOfferYourFareHeadingDisplayed() {
        return waitForElement(offerYourFareHeading).isDisplayed();
    }

    public boolean isSetFareFieldDisplayed() {
        return waitForElement(setFareField).isDisplayed();
    }

    public void clickSelectPaymentMethod() {
        waitForElement(selectPaymentMethod).click();
    }

    public void clickPaymentMethodButton() {
        waitForElement(firstPaymentMethod).click();
    }

    public boolean isSelectPaymentMethodDisplayed() {
        return waitForElement(selectPaymentMethod).isDisplayed();
    }

    public boolean isPromoCodeDisplayed() {
        return waitForElement(promoCode).isDisplayed();
    }

    public boolean isDoneButtonDisplayed() {
        return waitForElement(doneButton).isDisplayed();
    }

    public void clearSetFareField() {
        WebElement fareField = waitForElement(editFareText);
        fareField.clear();
    }

    public boolean isRecommendedFareDisplayed() {
        return waitForElement(recommendedFare).isDisplayed();
    }

    public void enterFare(String fare) {
        WebElement fareField = waitForElement(editFareText);
        fareField.click();  // Ensure the field is active
        fareField.clear();  // Clear any existing value
        fareField.sendKeys(fare);
    }

    public void clickDone() {
        waitForElement(doneButton).click();
    }

    public void clickAutoAcceptOffer() {
        waitForElement(autoAcceptOfferToggle).click();
    }

    public void clickFindDriver() {
        wait.until(ExpectedConditions.elementToBeClickable(findDriverButton)).click();
    }

    public boolean isLookingForDriverDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lookingForDriverMessage)).isDisplayed();
    }

    public boolean isPinPointIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pinpointIcon)).isDisplayed();
    }

    public boolean waitForDriverOfferCard() {
        try {
            wait.withTimeout(10, TimeUnit.SECONDS);
            wait.until(ExpectedConditions.visibilityOfElementLocated(driverOfferCard));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void acceptFirstDriverOffer() {
        WebElement acceptBtn = wait.until(ExpectedConditions.elementToBeClickable(acceptOfferButton));
        TouchAction action = new TouchAction((AndroidDriver) driver);
        action.tap(ElementOption.element((MobileElement) acceptBtn)).perform();
    }

    public boolean isArrivalTimeDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(arrivalTime)).isDisplayed();
    }

    public boolean isDriverCarInfoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(driverCarInfo)).isDisplayed();
    }

    public boolean isContactDriverButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(contactDriverButton)).isDisplayed();
    }

    public boolean isSafetyButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(safetyButton)).isDisplayed();
    }

}
