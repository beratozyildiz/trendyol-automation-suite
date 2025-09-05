package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MainPage;
import utils.LoggerUtil;

public class MainPageTests extends BaseTest {
    LoggerUtil log = new LoggerUtil(MainPageTests.class);
    MainPage mainPage;

    @Test(retryAnalyzer = utils.RetryAnalyzer.class, description = "Insider QA position appliance flow via jobs.lever")
    public void positiveSearchCase() throws InterruptedException {
        mainPage = new MainPage();
        String searchedText ="shoes";
        String size = "36";
        String minPrice = "500";
        String maxPrice = "1000";
        log.info("Trendyol Test is started");

        mainPage.navigateToTheMainPage();
        Assert.assertTrue(mainPage.isMainPageLoaded(), "Main page is not loaded");
        log.info("Main page is loaded successfully");

        mainPage.closeGenderPopup();
        log.info("Gender Popup is closed");
        mainPage.acceptCookies();
        log.info("All cookies are accepted");

        mainPage.searchText(searchedText);
        log.info("Search is done");
        Assert.assertTrue(mainPage.productsCount() > 0,"No results found for the searched text!");
        log.info("Total count of products: "+ String.valueOf(mainPage.productsCount()));
        log.info("There is product result for the searched text");

        mainPage.applySizeFilter(size);
        log.info("Size filtering is applied");

        mainPage.applyPriceRangeFilter(minPrice,maxPrice);
        log.info("Price filtering is applied");

        Assert.assertTrue(mainPage.compareText(searchedText),"Searched keyword is not appeared on the page");
        log.info("Searched keyword is displayed on the page");

        Assert.assertFalse(mainPage.compareProductsCountAfterScroll(),"The counts are same, therefore the paginaton is not working");
        log.info("Total count of products: "+ String.valueOf(mainPage.productsCount()));
        log.info("The counts are not same therefore the pagination is working");

    }


    @Test(retryAnalyzer = utils.RetryAnalyzer.class, description = "Insider QA position appliance flow via jobs.lever")
    public void negativeSearchCase(){
        mainPage = new MainPage();
        String searchedText ="********";
        log.info("Trendyol Test is started");

        mainPage.navigateToTheMainPage();
        Assert.assertTrue(mainPage.isMainPageLoaded(), "Main page is not loaded");
        log.info("Main page is loaded successfully");

        mainPage.closeGenderPopup();
        log.info("Gender Popup is closed");

        mainPage.acceptCookies();
        log.info("All cookies are accepted");

        mainPage.searchText(searchedText);
        log.info("Search is done");
        Assert.assertTrue(mainPage.is404PageLoaded(), "Main page is not loaded");
        log.info("404 Not Found Page is displayed successfully");

    }
}
