package pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import java.util.concurrent.TimeUnit;

public class EnterPhoneNumScreen {
    private AndroidDriver driver;

    // Locators
    private By phoneNumberField = By.id("sinet.startup.inDriver:id/ui_phone_compact_layout_edit_text");
    private By countryDropdown = By.id("sinet.startup.inDriver:id/ui_phone_compact_layout_flag_layout");
    private By nextButton = By.id("sinet.startup.inDriver:id/authorization_phone_simplified_btn_next");
    private By searchCountryField = By.id("sinet.startup.inDriver:id/country_dialog_edittext_city_name");
    private By mozambiqueCountry = By.id("sinet.startup.inDriver:id/cell_title_view");
    private By invalidPhoneNumErrorMsg = By.id("sinet.startup.inDriver:id/etl_help_text");

    // Constructor
    public EnterPhoneNumScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    // Helper method to get an element
    private WebElement getElement(By locator) {
        return driver.findElement(locator);
    }

    // Methods to check if elements are displayed
    public boolean isPhoneNumberFieldDisplayed() {
        return getElement(phoneNumberField).isDisplayed();
    }

    public boolean isCountryDropdownDisplayed() {
        return getElement(countryDropdown).isDisplayed();
    }

    public boolean isNextButtonDisplayed() {
        return getElement(nextButton).isDisplayed();
    }

    //Select Country (Mozambique)
    public void selectMozambique() {
        getElement(countryDropdown).click();  // Open country selection
        System.out.println("Clicked on country dropdown.");

        if (getElement(searchCountryField).isDisplayed()) {
            System.out.println("Search field is displayed.");
            getElement(searchCountryField).sendKeys("Mozambique");  // Search for Mozambique
            System.out.println("Typed 'Mozambique' in search field.");

            getElement(mozambiqueCountry).click();  // Select Mozambique
            System.out.println("Selected 'Mozambique' as the country.");
        } else {
            System.out.println("Search field not found!");
        }
    }

    public void enterPhoneNumber(String phoneNumber) {
        WebDriverWait wait = new WebDriverWait(driver, 10, TimeUnit.SECONDS.ordinal()); // Use old constructor

        // Wait for the phone number field to be visible and clickable
        wait.until(ExpectedConditions.elementToBeClickable(phoneNumberField));

        getElement(phoneNumberField).click();
        getElement(phoneNumberField).sendKeys(phoneNumber);

        System.out.println("Entered phone number: " + phoneNumber);
    }

    public void clickNextButton() {
        getElement(nextButton).click();
        System.out.println("Clicked on Next button.");
    }

    public boolean isInvalidPhoneNumErrorMsgDisplayed() {
        return getElement(invalidPhoneNumErrorMsg).isDisplayed();
    }

    public boolean isEmptyPhoneNumberErrorMsgDisplayed() {
        return getElement(invalidPhoneNumErrorMsg).isDisplayed();
    }

    public void clearPhoneNumberField() {
        getElement(phoneNumberField).clear();
        System.out.println("Phone number field cleared.");
    }

}
