package lib.ui;


import io.appium.java_client.AppiumDriver;

abstract public class NavigationUI extends MainPageObject{

    protected static String
    SAVED_BUTTON,
    GO_BACK_BUTTON;

    public NavigationUI (AppiumDriver driver){
        super (driver);
    }
    public void goBackButtonClick(){
        this.waitForElementAndClick(GO_BACK_BUTTON,
                "Элемент 'Перейти вверх' не найден",
                90
        );
    }
    public void clickSaved(){
        this.waitForElementAndClick(SAVED_BUTTON,
                "Элемент 'Сохраненные' не найден",
                90
        );
    }
}
