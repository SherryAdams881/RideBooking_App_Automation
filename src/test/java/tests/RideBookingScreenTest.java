package tests;

import core.BaseTestClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RideBookingScreen;

import java.util.concurrent.TimeUnit;
 
public class RideBookingScreenTest extends BaseTestClass {

    private RideBookingScreen rideBookingScreen;

    @BeforeMethod
    public void setUpTest() {
        rideBookingScreen = new RideBookingScreen(driver);
    }


    @Test
    public void testRideBookingScreenElements() {
        // Verify all important elements are displayed
        Assert.assertTrue(rideBookingScreen.isRideAcDisplayed(), "Ride AC option is not displayed!");
        Assert.assertTrue(rideBookingScreen.isRideMiniDisplayed(), "Ride Mini option is not displayed!");
        Assert.assertTrue(rideBookingScreen.isCurrentLocationDisplayed(), "Current Location input is not displayed!");
        Assert.assertTrue(rideBookingScreen.isDestinationDisplayed(), "Destination input is not displayed!");
        Assert.assertTrue(rideBookingScreen.isOfferYourFareDisplayed(), "Offer Fare field is not displayed!");
        Assert.assertTrue(rideBookingScreen.isFindDriverButtonDisplayed(), "Find a Driver button is not displayed!");

        System.out.println("All elements verified successfully!");
    }

    @Test (dependsOnMethods = "testRideBookingScreenElements")
    public void testSetLocationAndDestination() {
        // Click on current location
        rideBookingScreen.clickCurrentLocation();

        // Verify elements on 'Enter Your Route' screen
        Assert.assertTrue(rideBookingScreen.isEnterYourRouteDisplayed(), "Enter Your Route heading is not displayed");
        Assert.assertTrue(rideBookingScreen.isFromFieldDisplayed(), "From field is not displayed");
        Assert.assertTrue(rideBookingScreen.isToFieldDisplayed(), "To field is not displayed");
        Assert.assertTrue(rideBookingScreen.isRecentCurrentLocationDisplayed(), "Recent current location is not displayed");

        // Select current location from recent
        rideBookingScreen.selectCurrentLocation();

        // Verify recent destination is displayed
        Assert.assertTrue(rideBookingScreen.isRecentDestinationDisplayed(), "Recent destination is not displayed");

        // Select recent destination
        rideBookingScreen.selectRecentDestination();

        // Verify we are back on the ride booking screen and auto accept offer is displayed
        Assert.assertTrue(rideBookingScreen.isAutoAcceptOfferDisplayed(), "Auto accept offer is not displayed");
    }

    @Test (dependsOnMethods = {"testRideBookingScreenElements", "testSetLocationAndDestination"})
    public void testAdjustRideFare() {
        // Click on offer your fare
        rideBookingScreen.clickOfferYourFare();

        // Verify elements on 'Offer Your Fare' screen
        Assert.assertTrue(rideBookingScreen.isOfferYourFareHeadingDisplayed(), "Offer your fare heading is not displayed");
        Assert.assertTrue(rideBookingScreen.isSetFareFieldDisplayed(), "Set fare field is not displayed");
        Assert.assertTrue(rideBookingScreen.isSelectPaymentMethodDisplayed(), "Select payment method is not displayed");
        Assert.assertTrue(rideBookingScreen.isPromoCodeDisplayed(), "Promo code is not displayed");
        Assert.assertTrue(rideBookingScreen.isDoneButtonDisplayed(), "Done button is not displayed");

        // Clear the set fare field
        rideBookingScreen.clearSetFareField();

        //Wait for recommended fare to appear
        Assert.assertTrue(rideBookingScreen.isRecommendedFareDisplayed(), "Recommended fare is not displayed");

        // Enter a new fare (e.g., 1000)
        rideBookingScreen.enterFare("1000");

        //set payment method
        rideBookingScreen.clickSelectPaymentMethod();
        rideBookingScreen.clickPaymentMethodButton();

        // Click on done
        rideBookingScreen.clickDone();

        //Ensure we're back on the ride booking screen
        Assert.assertTrue(rideBookingScreen.isAutoAcceptOfferDisplayed(), "Fare update failed");

        //rideBookingScreen.clickAutoAcceptOffer();
    }

    @Test (dependsOnMethods = {"testRideBookingScreenElements", "testSetLocationAndDestination", "testAdjustRideFare"})
    public void testCreateRide() {
        // Click on 'Find a Driver' button
        rideBookingScreen.clickFindDriver();

        // Wait until driver offer card appears (maximum wait time 10 seconds)
        Assert.assertTrue(rideBookingScreen.waitForDriverOfferCard(), "Driver offer card did not appear in time");

        // Accept first driver offer
        rideBookingScreen.acceptFirstDriverOffer();

        // Verify redirected to 'Driver is Arriving' screen
        Assert.assertTrue(rideBookingScreen.isArrivalTimeDisplayed(), "Arrival time not displayed");
        Assert.assertTrue(rideBookingScreen.isDriverCarInfoDisplayed(), "Driver car info not displayed");
        Assert.assertTrue(rideBookingScreen.isContactDriverButtonDisplayed(), "Contact driver button not displayed");
        Assert.assertTrue(rideBookingScreen.isSafetyButtonDisplayed(), "Safety button not displayed");
    }






}
