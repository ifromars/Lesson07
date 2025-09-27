package lib.ui;


import io.appium.java_client.AppiumDriver;

public class NavigationUI extends MainPageObject{

    private static final String
    SAVED_BUTTON = "androidUIAutomator:new UiSelector().resourceId(\"org.wikipedia:id/navigation_bar_item_icon_view\").instance(1)",
    GO_BACK_BUTTON = "accessibilityId:Перейти вверх";

    public NavigationUI (AppiumDriver driver){
        super (driver);
    }
    public void goBackButtonClick(){
        this.waitForElementAndClick(GO_BACK_BUTTON,
                "Элемент 'Перейти вверх' не найден",
                10
        );
    }
    public void clickSaved(){
        this.waitForElementAndClick(SAVED_BUTTON,
                "Элемент 'Сохраненные' не найден",
                10
        );
    }
}
