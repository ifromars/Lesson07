package tests;

import lib.CoreTestCase;
import lib.ui.OnboardingPageObject;
import lib.ui.SearchPageObject;
import org.junit.Test;

public class SearchTests extends CoreTestCase {

    @Test
    public void testFindSearchTitle(){
        SearchPageObject SearchPageObject = new SearchPageObject(driver);
        OnboardingPageObject OnboardingPageObject = new OnboardingPageObject(driver);
        OnboardingPageObject.skipOnboarding();
        SearchPageObject.initSearchInput();
    }

    @Test
    public void testSearch(){
        SearchPageObject SearchPageObject = new SearchPageObject(driver);
        OnboardingPageObject OnboardingPageObject = new OnboardingPageObject(driver);
        OnboardingPageObject.skipOnboarding();
        SearchPageObject.initSearchInput();
        SearchPageObject.typeSearchLine("Java");
        SearchPageObject.waitForSearchResult("язык программирования");

    }
    @Test
    public void testCancelSearch(){
        SearchPageObject SearchPageObject = new SearchPageObject(driver);
        OnboardingPageObject OnboardingPageObject = new OnboardingPageObject(driver);

        OnboardingPageObject.skipOnboarding();
        SearchPageObject.initSearchInput();
        SearchPageObject.typeSearchLine("Java");
        SearchPageObject.waitForSearchResult("язык программирования");
        SearchPageObject.waitForCancelSearchButtonToAppear();
        SearchPageObject.clickCancelSearchButton();
        SearchPageObject.waitForCancelSearchButtonToDisappear();
    }




    @Test
    public void testAmountOfNotEmptySearch(){
        OnboardingPageObject OnboardingPageObject = new OnboardingPageObject(driver);
        SearchPageObject SearchPageObject = new SearchPageObject(driver);

        OnboardingPageObject.skipOnboarding();
        SearchPageObject.initSearchInput();
        String searchString = "Дискография Linkin Park";
        SearchPageObject.typeSearchLine(searchString);
        int amountOfSearchResult = SearchPageObject.getAmountOfFoundArticles();

        assertTrue("Слишком мало результатов",
                amountOfSearchResult > 0);
    }

    @Test
    public void testAmountOfEmptySearch(){
        OnboardingPageObject OnboardingPageObject = new OnboardingPageObject(driver);
        SearchPageObject SearchPageObject = new SearchPageObject(driver);

        OnboardingPageObject.skipOnboarding();
        SearchPageObject.initSearchInput();
        String searchString = "zxcvbasdfqwer";
        SearchPageObject.typeSearchLine(searchString);
        SearchPageObject.waitForEmptySearchResultLabel();
        SearchPageObject.assertThereIsNoResultsOfSearch();
    }
}
