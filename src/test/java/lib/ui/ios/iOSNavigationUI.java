package lib.ui.ios;

import io.appium.java_client.AppiumDriver;
import lib.ui.NavigationUI;

public class iOSNavigationUI extends NavigationUI {

    static {
        SAVED_BUTTON = "accessibilityId:tabbar-save";
        GO_BACK_BUTTON = "accessibilityId:Лента";
    }

    public iOSNavigationUI (AppiumDriver driver){
        super(driver);
    }
}
