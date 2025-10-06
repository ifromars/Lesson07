package tests;

import lib.CoreTestCase;
import lib.Platform;
import lib.ui.*;
import lib.ui.factories.ArticlePageObjectFactory;
import lib.ui.factories.MyListsPageObjectFactory;
import lib.ui.factories.NavigationPageObjectFactory;
import lib.ui.factories.SearchPageObjectFactory;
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
//        if (Platform.getInstance().isiOS()){
//            ArticlePageObject.clickGotItiOS();
//            ArticlePageObject.clickGotItiOS();
//            ArticlePageObject.clickGotItiOS();
//        }

        String articleTitle = ArticlePageObject.getArticleTitle("Java");
        System.out.println(articleTitle);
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
}
