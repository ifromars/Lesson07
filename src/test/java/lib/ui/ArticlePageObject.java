package lib.ui;


import io.appium.java_client.AppiumDriver;

import org.openqa.selenium.WebElement;

public class ArticlePageObject extends MainPageObject {

    private static final String
            SKIP_GAMES_BUTTON = "androidUIAutomator:new UiSelector().resourceId(\"org.wikipedia:id/closeButton\")",
            TITLE_ELEMENT_TPL = "androidUIAutomator:new UiSelector().text(\"{TITLE}\").instance(0)",
            FOOTER_ELEMENT = "xpath://*[@text = 'Просмотреть статью в браузере']",
            SAVE_PAGE_TO_LIST = "id:org.wikipedia:id/page_save",
            SAVE_PAGE_OK_BUTTON = "id:org.wikipedia:id/snackbar_action",
            SAVE_PAGE_FOLDER_NAME = "id:org.wikipedia:id/text_input",
            OK_BUTTON = "id:android:id/button1";

    private static String getTitleElement(String substring){
        return TITLE_ELEMENT_TPL.replace("{TITLE}", substring);
    }
    public ArticlePageObject (AppiumDriver driver){
        super (driver);
    }

    public void closeWikipediaGamesSuggestion(){
        this.waitForElementAndClick(SKIP_GAMES_BUTTON, "Кнопки 'Пропустить' нет", 15);
    }

    public WebElement waitForTitleElement(String substring){
        String getTitleElement = getTitleElement(substring);
        return  this.waitForElementPresent(getTitleElement,
                "Не могу найти заголовок",
                15);
    }

    public String getArticleTitle(String substring){
        WebElement title_element = waitForTitleElement(substring);
        return title_element.getText();
    }

    public void swipeToFooter(){
        this.swipeUpToFindElement(FOOTER_ELEMENT,
                "Футер статьи не найден",
                20);
    }

    public void saveArticleToMyList(String nameOfFolder){
        this.waitForElementAndClick(SAVE_PAGE_TO_LIST,
                "Элемент 'Сохранить в список' не найден",
                10
        );
        this.waitForElementAndClick(SAVE_PAGE_OK_BUTTON,
                "Тост не найден",
                10
        );

        this.waitForElementAndSendKeys(SAVE_PAGE_FOLDER_NAME,
                nameOfFolder,
                "Поле ввода не найдено" ,
                10);
        this.waitForElementAndClick(OK_BUTTON,
                "Элемент 'Ок' не найден",
                10
        );
    }

}
