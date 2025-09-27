package lib.ui;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class SearchPageObject extends MainPageObject{

    private static final String
            SEARCH_INIT_ELEMENT = "xpath://*[@text='Поиск по Википедии']",
            SEARCH_INPUT = "xpath://*[@text = 'Поиск по Википедии']",
            CANCEL_SEARCH_BUTTON = "id:org.wikipedia:id/search_close_btn",
            SEARCH_RESULT_TPL = "xpath://*[@resource-id='org.wikipedia:id/search_results_list']//*[@text='{SUBSTRING}']",
            SEARCH_RESULT_ITEM = "xpath://*[@resource-id='org.wikipedia:id/search_results_list']//*[@resource-id='org.wikipedia:id/page_list_item_title']",
            EMPTY_RESULT_LABEL="xpath://*[@text='Ничего не найдено']";

    /*Шаблоны*/
    private static String getResultSearchElement(String substring){
        return SEARCH_RESULT_TPL.replace("{SUBSTRING}", substring);
    }
    /*Шаблоны*/

    public SearchPageObject(AppiumDriver driver){
        super(driver);
    }

    public void initSearchInput(){

        this.waitForElementPresent(SEARCH_INIT_ELEMENT, "не могу поле поиска после нажатия на поиск");
        this.waitForElementAndClick(SEARCH_INIT_ELEMENT, "не могу найти поиск", 15);
    }
    public void typeSearchLine(String searchLine){
        this.waitForElementAndSendKeys(SEARCH_INPUT, searchLine,"Не могу написать в поиск",10);
    }

    public void waitForCancelSearchButtonToAppear(){
        this.waitForElementPresent(CANCEL_SEARCH_BUTTON, "Кнопки отменить поиск нет");


    }
    public void waitForCancelSearchButtonToDisappear(){
        this.waitForElementNotPresent(CANCEL_SEARCH_BUTTON,"Кнопка еще тут",10);
    }
    public void clickCancelSearchButton(){
        this.waitForElementAndClick(CANCEL_SEARCH_BUTTON,"Кнопка не нажалась",10);
    }
    public void waitForSearchResult(String substring){
        String searchResultXpath = getResultSearchElement(substring);
        this.waitForElementPresent(searchResultXpath, "Текст не найден по xpath " + searchResultXpath);
    }
    public void clickByArticleWithSubstring(String substring){
        String searchResultXpath = getResultSearchElement(substring);
        this.waitForElementAndClick(searchResultXpath, "Текст не найден по xpath, клик невозможен " + searchResultXpath,  15);
    }
    public int getAmountOfFoundArticles(){

        this.waitForElementPresent(SEARCH_RESULT_ITEM,
                "Не могу найти текст на странице ",
                15
        );
        return this.getAmountOfElements(SEARCH_RESULT_ITEM);
    }
    public void waitForEmptySearchResultLabel(){

        this.waitForElementPresent(EMPTY_RESULT_LABEL,
                "Не могу найти надпись по запросу",
                15
        );
    }

    public void assertThereIsNoResultsOfSearch(){
        this.assertElementNotPresent(
                SEARCH_RESULT_ITEM,
                "Поиск не пустой."
        );
    }
}
