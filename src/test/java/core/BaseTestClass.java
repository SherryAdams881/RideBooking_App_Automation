package core;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;
 

public class BaseTestClass {
    public static AndroidDriver driver;

    @BeforeClass
    public static void setup() throws MalformedURLException {
        startApp(); // Start Appium session
    }

    public static void startApp() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
        capabilities.setCapability(MobileCapabilityType.PLATFORM_VERSION, "13");
        capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "R3CN803K36N");
        capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");

        // Ensure app launches correctly from any state
        capabilities.setCapability("appPackage", "sinet.startup.inDriver");
        capabilities.setCapability("appActivity", "sinet.startup.inDriver.activities.SplashActivity");
        capabilities.setCapability("noReset", true); // Keeps user logged in
        capabilities.setCapability("fullReset", false);
        capabilities.setCapability("dontStopAppOnReset", true);
        capabilities.setCapability("autoGrantPermissions", true);

        // Close the app first (if running), then relaunch to ensure it starts fresh
        if (driver != null) {
            driver.terminateApp("sinet.startup.inDriver"); // Closes the app
        }

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), capabilities);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        System.out.println("App Launched Successfully!");
    }

    @AfterClass
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
