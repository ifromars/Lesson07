package lib;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.remote.options.BaseOptions;
import junit.framework.TestCase;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.ScreenOrientation;

import java.io.File;
import java.net.URI;
import java.time.Duration;

public class CoreTestCase extends TestCase {

    private static final String PLATFORM_IOS="iOS";
    private static final String PLATFORM_ANDROID="android";

    String platform = System.getenv("PLATFORM");


    protected AppiumDriver driver;

    private static String appiumURL = "http://localhost:4723/";
    String appPath = new File("apks/org.wikipedia.apk").getAbsolutePath();
    String appPathiOS = new File("apks/Wikipedia.app").getAbsolutePath();

    @Override
    protected void setUp() throws Exception{
        super.setUp();

        //Использовал Capabilities вместо DesiredCapabilities
        Capabilities options = this.getCapabilitiesByPlatform(platform);

        driver = getDriverByPlatform(platform,options);
        this.rotateScreenPortrait();

    }
    // Добавил что бы приложение закрывалось после теста
    @Override
    protected void tearDown() throws Exception {
        if (driver != null) {
            driver.quit();
        }
        super.tearDown();
    }

    private AppiumDriver getDriverByPlatform(String platform, Capabilities options) throws Exception{

        if(platform.equals(PLATFORM_ANDROID)){
            return new AndroidDriver(
                    new URI(appiumURL).toURL(),
                    options
            );
        }else if (platform.equals(PLATFORM_IOS)) {
            return new IOSDriver(
                    new URI(appiumURL).toURL(),
                    options
            );
        } else {
            throw new Exception("Cannot define driver type. Platform value: " + platform);
        }

    }

    private Capabilities getCapabilitiesByPlatform(String platform) throws Exception {

        if (platform.equals(PLATFORM_ANDROID)) {
            return new BaseOptions()
                    .amend("platformName", "Android")
                    .amend("appium:deviceName", "emulator-5554")
                    .amend("appium:appPackage", "org.wikipedia")
                    .amend("appium:appActivity", ".main.MainActivity")
                    .amend("appium:automationName", "UiAutomator2")
                    .amend("appium:app", appPath);


        } else if (platform.equals(PLATFORM_IOS)) {
            return new BaseOptions()
                    .amend("platformName", "iOS")
                    .amend("appium:platformVersion", "18.1")
                    .amend("appium:deviceName", "iPhone 16")
                    .amend("appium:automationName", "XCUITest")
                    .amend("appium:app", appPathiOS)
                    .amend("wdaLaunchTimeout", 1000000);
        } else {
            throw new Exception("Could not define env");
        }
    }



    protected void rotateScreenPortrait() {
        if (platform.equals(PLATFORM_ANDROID)) {
            ((AndroidDriver) driver).rotate(ScreenOrientation.PORTRAIT);
        } else if (platform.equals(PLATFORM_IOS)) {
            ((IOSDriver) driver).rotate(ScreenOrientation.PORTRAIT);
        }
    }

    protected void rotateScreenLandscape() {
        if (platform.equals(PLATFORM_ANDROID)) {
            ((AndroidDriver) driver).rotate(ScreenOrientation.LANDSCAPE);
        } else if (platform.equals(PLATFORM_IOS)) {
            ((IOSDriver) driver).rotate(ScreenOrientation.LANDSCAPE);
        }
    }

    protected void sendAppToBack(int duration) {
        if (platform.equals(PLATFORM_ANDROID)) {
            ((AndroidDriver) driver).runAppInBackground(Duration.ofSeconds(duration));
        } else if (platform.equals(PLATFORM_IOS)) {
            ((IOSDriver) driver).runAppInBackground(Duration.ofSeconds(duration));
        }
    }
}
