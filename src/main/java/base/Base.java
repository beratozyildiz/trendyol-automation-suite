package base;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Driver;
import utils.LocatorReader;

import java.time.Duration;
import java.util.List;

public class Base {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected LocatorReader reader;

    public Base() {
        this.driver = Driver.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.reader = new LocatorReader("locators.xml");
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    public String getText(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator)).getText();
    }
    public void search(By locator, String text) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).clear();
        wait.until(ExpectedConditions.elementToBeClickable(locator)).sendKeys(text);
    }

    public boolean isElementVisible(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public List<WebElement> productsList(By locator){
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    public void scrollToTheEnd() throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(3000);
    }


    public void acceptCookiesIfVisible(By locator1, By locator2) {
        try {
            WebElement cookieBar = driver.findElement(locator1);
            if (cookieBar.isDisplayed()) {
                WebElement acceptBtn = driver.findElement(locator2);
                acceptBtn.click();
            }
        } catch (NoSuchElementException | ElementNotInteractableException | StaleElementReferenceException ignored) {

        }
    }
}
