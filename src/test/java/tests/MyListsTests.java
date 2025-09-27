package tests;

import lib.CoreTestCase;
import lib.ui.*;
import org.junit.Test;

public class MyListsTests extends CoreTestCase {
    @Test
    public void testSaveFirstArticleToMyList(){
        OnboardingPageObject OnboardingPageObject = new OnboardingPageObject(driver);
        OnboardingPageObject.skipOnboarding();

        SearchPageObject SearchPageObject = new SearchPageObject(driver);
        SearchPageObject.initSearchInput();
        SearchPageObject.typeSearchLine("Java");
        SearchPageObject.clickByArticleWithSubstring("язык программирования");

        ArticlePageObject ArticlePageObject = new ArticlePageObject(driver);
        ArticlePageObject.closeWikipediaGamesSuggestion();
        ArticlePageObject.waitForTitleElement("Java");
        String articleTitle = ArticlePageObject.getArticleTitle("Java");
        String nameOfFolder = "Test";
        ArticlePageObject.saveArticleToMyList(nameOfFolder);

        NavigationUI NavigationUI = new NavigationUI(driver);
        NavigationUI.goBackButtonClick();
        NavigationUI.goBackButtonClick();
        NavigationUI.clickSaved();

        MyListsPageObject MyListsPageObject = new MyListsPageObject(driver);
        MyListsPageObject.openFolderByName(nameOfFolder);
        MyListsPageObject.closePopUpMessage();
        MyListsPageObject.swipeArticleByTitleToDelete(articleTitle);
    }
}
