package lib.ui.android;

import io.appium.java_client.AppiumDriver;
import lib.ui.NavigationUI;

public class AndroidNavigationUI extends NavigationUI {

    static {
        SAVED_BUTTON = "androidUIAutomator:new UiSelector().resourceId(\"org.wikipedia:id/navigation_bar_item_icon_view\").instance(1)";
        GO_BACK_BUTTON = "accessibilityId:Перейти вверх";
    }

    public AndroidNavigationUI (AppiumDriver driver){
        super(driver);
    }
}
