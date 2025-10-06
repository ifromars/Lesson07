package tests;

import lib.CoreTestCase;
import lib.Platform;
import lib.ui.*;
import lib.ui.factories.ArticlePageObjectFactory;
import lib.ui.factories.MyListsPageObjectFactory;
import lib.ui.factories.NavigationPageObjectFactory;
import lib.ui.factories.SearchPageObjectFactory;
import org.junit.Assert;
import org.junit.Test;

public class MyListsTests extends CoreTestCase {

    private String nameOfFolder = "Test";

    @Test
    public void testSaveFirstArticleToMyList() {

        SearchPageObject SearchPageObject = SearchPageObjectFactory.get(driver);
        SearchPageObject.initSearchInput();
        SearchPageObject.typeSearchLine("Java");
        SearchPageObject.clickByArticleWithSubstring("зык программирования");

        ArticlePageObject ArticlePageObject = ArticlePageObjectFactory.get(driver);
        if (!Platform.getInstance().isiOS()) {
            ArticlePageObject.closeWikipediaGamesSuggestion();
        }
        ArticlePageObject.waitForTitleElement("Java");
        if (Platform.getInstance().isiOS()){
            ArticlePageObject.clickGotItiOS();
            ArticlePageObject.clickGotItiOS();
            ArticlePageObject.clickGotItiOS();
        }

        String articleTitle = ArticlePageObject.getArticleTitle("Java");
        if (Platform.getInstance().isAndroid()) {
            ArticlePageObject.saveArticleToMyList(nameOfFolder);
        } else {
            ArticlePageObject.saveArticleToSaved();
        }

        NavigationUI NavigationUI = NavigationPageObjectFactory.get(driver);
        NavigationUI.goBackButtonClick();
        if (Platform.getInstance().isAndroid()) {
            NavigationUI.goBackButtonClick();
        }
        NavigationUI.clickSaved();

        MyListsPageObject MyListsPageObject = MyListsPageObjectFactory.get(driver);
        if (Platform.getInstance().isAndroid()) {
            MyListsPageObject.openFolderByName(nameOfFolder);
        }
        MyListsPageObject.closePopUpMessage();
        MyListsPageObject.swipeArticleByTitleToDelete(articleTitle);
        if (Platform.getInstance().isiOS()){
            MyListsPageObject.deleteArticleFromList();
        }
    }

    @Test
    public void testSaveTwoArticlesToMyListAndDeleteOneOfTheArticles() {
        String nameOfFolder = "Всякое разное";

        // === Сохраняем первую статью: Java ===
        SearchPageObject searchPage = SearchPageObjectFactory.get(driver);
        searchPage.initSearchInput();
        searchPage.typeSearchLine("Java");
        searchPage.clickByArticleWithSubstring("зык программирования");

        ArticlePageObject articlePage = ArticlePageObjectFactory.get(driver);
        if (!Platform.getInstance().isiOS()) {
            articlePage.closeWikipediaGamesSuggestion();
        }
        articlePage.waitForTitleElement("Java");
        if (Platform.getInstance().isiOS()) {
            articlePage.clickGotItiOS();
            articlePage.clickGotItiOS();
            articlePage.clickGotItiOS();
        }

        String javaTitle = articlePage.getArticleTitle("Java");

        if (Platform.getInstance().isAndroid()) {
            articlePage.saveArticleToMyList(nameOfFolder);
        } else {
            articlePage.saveArticleToSaved();
        }

        NavigationUI navigationUI = NavigationPageObjectFactory.get(driver);
        navigationUI.goBackButtonClick();
        if (Platform.getInstance().isAndroid()) {
            navigationUI.goBackButtonClick(); // Возврат к результатам поиска на Android
        }else{
            searchPage.clickCancelSearchButton();
        }

        // === Сохраняем вторую статью: APK ===
        searchPage.initSearchInput();
        searchPage.typeSearchLine("APK");
        searchPage.clickByArticleWithSubstring("APK");

        articlePage.waitForTitleElement("APK");

        String apkTitle = articlePage.getArticleTitle("APK");

        if (Platform.getInstance().isAndroid()) {
            articlePage.saveArticleToExistingList(nameOfFolder);
        } else {
            articlePage.saveArticleToSaved();
        }

        // Возврат к главному экрану
        navigationUI.goBackButtonClick();
        if (Platform.getInstance().isAndroid()) {
            navigationUI.goBackButtonClick();
        }

        // Переход в "Сохранённые"
        navigationUI.clickSaved();

        // Открытие папки (только на Android)
        MyListsPageObject myListsPage = MyListsPageObjectFactory.get(driver);
        if (Platform.getInstance().isAndroid()) {
            myListsPage.openFolderByName(nameOfFolder);
        }
        myListsPage.closePopUpMessage();

        // Удаление статьи "Java"
        myListsPage.swipeArticleByTitleToDelete(javaTitle);
        if (Platform.getInstance().isiOS()) {
            myListsPage.deleteArticleFromList();
        }

        // Проверка: Java удалена, APK остаётся
        myListsPage.waitForArticleToDisappearByTitle(javaTitle);
        myListsPage.waitForArticleToAppearByTitle(apkTitle);

        // Дополнительная проверка: заголовок APK не изменился
        myListsPage.clickForArticleByTitle(apkTitle);
        articlePage.waitForTitleElement(apkTitle);
        String titleAfterDeletion = articlePage.getArticleTitle(apkTitle);

        Assert.assertEquals(
                "Название статьи изменилось после удаления другой статьи",
                apkTitle,
                titleAfterDeletion
        );
    }
}
