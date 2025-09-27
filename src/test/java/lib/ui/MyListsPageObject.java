package lib.ui;


import io.appium.java_client.AppiumDriver;

public class MyListsPageObject extends MainPageObject {

    public static final String
            FOLDER_NAME_TPL = "androidUIAutomator:new UiSelector().text(\"{FOLDER}\")",
            POP_UP_MESSAGE_BUTTON = "androidUIAutomator:new UiSelector().text(\"Понятно\")",
            ARTICLE_TITLE_TPL = "androidUIAutomator:new UiSelector().text(\"{ARTICLE}\")";

    private static String getArticleXpathName(String articleTitle) {
        return ARTICLE_TITLE_TPL.replace("{ARTICLE}", articleTitle);
    }

    private static String getFolderXpathName(String nameOfFolder) {
        return FOLDER_NAME_TPL.replace("{FOLDER}", nameOfFolder);
    }

    public MyListsPageObject(AppiumDriver driver) {
        super(driver);
    }

    public void openFolderByName(String nameOfFolder) {
        String nameOfFolderXpath = getFolderXpathName(nameOfFolder);
        this.waitForElementAndClick(nameOfFolderXpath,
                "Список 'Test' не найден",
                10
        );
    }

    public void closePopUpMessage() {
        this.waitForElementAndClick(POP_UP_MESSAGE_BUTTON,
                "ясно, понятно",
                10);
    }

    public void swipeArticleByTitleToDelete(String articleTitle) {
        this.waitForArticleToAppearByTitle(articleTitle);
        String ArticleXpathName = getArticleXpathName(articleTitle);
        this.swipeElementToLeft(ArticleXpathName,
                "Не найден список"
        );
        this.waitForArticleToDisappearByTitle(articleTitle);

    }
    public void waitForArticleToDisappearByTitle(String articleTitle){
        String ArticleXpathName = getArticleXpathName(articleTitle);
        this.waitForElementNotPresent(ArticleXpathName,
                "Элемент на странице" + articleTitle,
                10);

    }

    public void waitForArticleToAppearByTitle(String articleTitle){
        String ArticleXpathName = getArticleXpathName(articleTitle);
        this.waitForElementPresent(ArticleXpathName,
                "Элемент на странице" + articleTitle,
                10);

    }
}
