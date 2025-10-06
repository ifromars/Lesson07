package lib.ui.ios;

import io.appium.java_client.AppiumDriver;
import lib.ui.MyListsPageObject;

public class iOSMyListsPageObject extends MyListsPageObject {

    static{

        POP_UP_MESSAGE_BUTTON = "accessibilityId:Закрыть";
        ARTICLE_TITLE_TPL = "xpath://XCUIElementTypeStaticText[contains(@name,'{ARTICLE}')]";
        IOS_SWIPE_ACTION_DELETE = "accessibilityId:swipe action delete";
    }

    public iOSMyListsPageObject (AppiumDriver driver){
        super(driver);
    }
}
