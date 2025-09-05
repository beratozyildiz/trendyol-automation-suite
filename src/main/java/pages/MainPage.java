package pages;

import base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Objects;


public class MainPage extends Base {


    public void navigateToTheMainPage() {
        driver.get("https://trendyol.com/");
    }

    public boolean isMainPageLoaded() {
        By pageLoad = reader.getLocator("trendyolLogo");
        return isElementVisible(pageLoad);
    }

    public boolean is404PageLoaded(){
        By pageLoad = reader.getLocator("notFound404Header");
        return isElementVisible(pageLoad);
    }

    public void acceptCookies() {
        acceptCookiesIfVisible(reader.getLocator("cookiesBar"),reader.getLocator("acceptCookies"));
    }

    public void closeGenderPopup(){
        click(reader.getLocator("closeGenderPopUp"));
    }

    public void searchText(String text){
        search(reader.getLocator("searchBar"),text);
        click(reader.getLocator("searchIcon"));
    }

    public int productsCount(){
        List<WebElement> results = productsList(reader.getLocator("productsAfterSearch"));
        return results.size();
    }

    public boolean compareText(String searchedText){
        String resultText = getText(reader.getLocator("resultText"));
        return Objects.equals(searchedText, resultText);

    }

    public void applySizeFilter(String text){
        search(reader.getLocator("sizeFilter"),text);
        click(reader.getLocator("sizeResultItem"));
    }

    public void applyPriceRangeFilter(String minPrice,String maxPrice){
        click(reader.getLocator("expandPriceFilter"));
        search(reader.getLocator("minPriceFilter"),minPrice);
        search(reader.getLocator("maxPriceFilter"),maxPrice);
        click(reader.getLocator("priceRanceApplyFilter"));
    }

    public boolean compareProductsCountAfterScroll() throws InterruptedException {
        int countBeforeScroll = productsCount();
        Thread.sleep(1000);
        scrollToTheEnd();
        int countAfterScroll = productsCount();
       return Objects.equals(countBeforeScroll, countAfterScroll);
    }
}
