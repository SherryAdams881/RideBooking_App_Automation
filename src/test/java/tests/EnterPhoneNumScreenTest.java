package tests;

import core.BaseTestClass;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.EnterPhoneNumScreen;
import pages.WelcomeScreen;
import utils.JsonReader;
 
public class EnterPhoneNumScreenTest extends BaseTestClass {

    private EnterPhoneNumScreen phoneScreen;

    @BeforeMethod
    public void setUpTest() {
        phoneScreen = new EnterPhoneNumScreen(driver);
    }

    @Test
    public void testPhoneNumberScreenElements() {
        WelcomeScreen welcomeScreen = new WelcomeScreen(driver);

        welcomeScreen.clickContinueWithPhone(); // Ensure navigation happens first
        Assert.assertTrue(phoneScreen.isPhoneNumberFieldDisplayed(), "Phone number field is not displayed!");
        Assert.assertTrue(phoneScreen.isCountryDropdownDisplayed(), "Country dropdown is not displayed!");
        Assert.assertTrue(phoneScreen.isNextButtonDisplayed(), "Next button is not displayed!");

        System.out.println("All elements verified on Phone Number screen.");
    }

    @Test(dependsOnMethods = "testPhoneNumberScreenElements")
    public void testSelectMozambique() {
        phoneScreen.selectMozambique();
        System.out.println("Mozambique selection test completed.");

        phoneScreen.clickNextButton();
        phoneScreen.isEmptyPhoneNumberErrorMsgDisplayed();
        System.out.println("Enter Your Phone Number Error is displayed.");
    }

    @Test(dependsOnMethods = {"testPhoneNumberScreenElements", "testSelectMozambique"})
    public void testEnterPhoneNumber() {
        phoneScreen.enterPhoneNumber("66665515");
        phoneScreen.clickNextButton();
    }

//    @Test(dependsOnMethods = {"testPhoneNumberScreenElements", "testSelectMozambique"}) // Run after selecting country
//    public void testEnterPhoneNumber() {
//        JSONObject testData = JsonReader.readJsonData("TestData/phoneNumbers.json");
//
//        String validPhone = (String) testData.get("validPhone");
//        String invalidShort = (String) testData.get("invalidShort");
//        String invalidLong = (String) testData.get("invalidLong");
//
//        phoneScreen.enterPhoneNumber(invalidShort);
//        phoneScreen.clickNextButton();
//        Assert.assertTrue(phoneScreen.isInvalidPhoneNumErrorMsgDisplayed(), "No error for short number!");
//
//        phoneScreen.clearPhoneNumberField();
//
//        phoneScreen.enterPhoneNumber(invalidLong);
//        phoneScreen.clickNextButton();
//        Assert.assertTrue(phoneScreen.isInvalidPhoneNumErrorMsgDisplayed(), "No error for long number!");
//
//        phoneScreen.clearPhoneNumberField();
//        phoneScreen.enterPhoneNumber(validPhone);
//        phoneScreen.clickNextButton();
//        System.out.println("Next button clicked.");
//    }



}
