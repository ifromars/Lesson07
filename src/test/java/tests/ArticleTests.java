package tests;

import lib.CoreTestCase;
import lib.ui.ArticlePageObject;
import lib.ui.OnboardingPageObject;
import lib.ui.SearchPageObject;
import org.junit.Test;

public class ArticleTests extends CoreTestCase {
    @Test
    public void testCompareArticleTest(){
        OnboardingPageObject OnboardingPageObject = new OnboardingPageObject(driver);
        SearchPageObject SearchPageObject = new SearchPageObject(driver);
        ArticlePageObject ArticlePageObject = new ArticlePageObject(driver);

        OnboardingPageObject.skipOnboarding();
        SearchPageObject.initSearchInput();
        SearchPageObject.typeSearchLine("Java");
        SearchPageObject.clickByArticleWithSubstring("язык программирования");
        ArticlePageObject.closeWikipediaGamesSuggestion();
        String articleTitle =ArticlePageObject.getArticleTitle("Java");

        assertEquals("Неожиданное сообщение",
                "Java",
                articleTitle);
    }

    @Test
    public void testSwipeArticleTest(){
        OnboardingPageObject OnboardingPageObject = new OnboardingPageObject(driver);
        SearchPageObject SearchPageObject = new SearchPageObject(driver);
        ArticlePageObject ArticlePageObject = new ArticlePageObject(driver);

        OnboardingPageObject.skipOnboarding();
        SearchPageObject.initSearchInput();
        SearchPageObject.typeSearchLine("APK");
        SearchPageObject.clickByArticleWithSubstring("файловый формат упакованных приложений, который используется операционной системой Android");
        ArticlePageObject.closeWikipediaGamesSuggestion();
        ArticlePageObject.waitForTitleElement("APK");
        ArticlePageObject.swipeToFooter();

    }
}
