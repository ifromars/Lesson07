package lib.ui.android;

import io.appium.java_client.AppiumDriver;
import lib.ui.MyListsPageObject;

public class AndroidMyListsPageObject extends MyListsPageObject {

    static{
        FOLDER_NAME_TPL = "androidUIAutomator:new UiSelector().text(\"{FOLDER}\")";
        POP_UP_MESSAGE_BUTTON = "androidUIAutomator:new UiSelector().text(\"Понятно\")";
        ARTICLE_TITLE_TPL = "androidUIAutomator:new UiSelector().text(\"{ARTICLE}\")";
        IOS_SWIPE_ACTION_DELETE = "accessibilityId:swipe action delete";
    }

    public AndroidMyListsPageObject (AppiumDriver driver){
        super(driver);
    }
}
