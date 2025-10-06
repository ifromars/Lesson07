package lib;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import junit.framework.TestCase;
import lib.ui.OnboardingPageObject;
import lib.ui.WelcomePageObject;
import org.openqa.selenium.ScreenOrientation;

import java.time.Duration;

public class CoreTestCase extends TestCase {


    protected AppiumDriver driver;



    @Override
    protected void setUp() throws Exception{
        super.setUp();
        driver = Platform.getInstance().getDriver();
        this.rotateScreenPortrait();
        this.skipWelcomeForiOSApp();

    }
    // Добавил что бы приложение закрывалось после теста
    @Override
    protected void tearDown() throws Exception {
        if (driver != null) {
            driver.quit();
        }
        super.tearDown();
    }

    protected void rotateScreenPortrait() {
        if (Platform.getInstance().isAndroid()) {
            ((AndroidDriver) driver).rotate(ScreenOrientation.PORTRAIT);
        } else if (Platform.getInstance().isiOS()) {
            ((IOSDriver) driver).rotate(ScreenOrientation.PORTRAIT);
        }
    }

    protected void rotateScreenLandscape() {
        if (Platform.getInstance().isAndroid()) {
            ((AndroidDriver) driver).rotate(ScreenOrientation.LANDSCAPE);
        } else if (Platform.getInstance().isiOS()) {
            ((IOSDriver) driver).rotate(ScreenOrientation.LANDSCAPE);
        }
    }

    protected void sendAppToBack(int duration) {
        if (Platform.getInstance().isAndroid()) {
            ((AndroidDriver) driver).runAppInBackground(Duration.ofSeconds(duration));
        } else if (Platform.getInstance().isiOS()) {
            ((IOSDriver) driver).runAppInBackground(Duration.ofSeconds(duration));
        }
    }

    private void skipWelcomeForiOSApp(){
        if(Platform.getInstance().isiOS()){
            WelcomePageObject welcomePageObject = new WelcomePageObject(driver);
            welcomePageObject.clickSkip();
        }else if(Platform.getInstance().isAndroid()){
            OnboardingPageObject onboardingPageObject = new OnboardingPageObject(driver);
            onboardingPageObject.skipOnboarding();
        }
    }
}
