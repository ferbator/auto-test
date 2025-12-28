package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = By.id("searchInput");
    private final By searchButton = By.id("searchButton");
    private final By mainPageLink = By.id("n-mainpage-description");
    private final By wikiLogo = By.cssSelector("#p-logo a.mw-wiki-logo, #p-navigation .mw-wiki-logo");
    private final By englishLink = By.cssSelector("#js-link-box-en");


    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void enterSearchText(String text) {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        wait.until(ExpectedConditions.visibilityOf(link));
        link.clear();
        link.sendKeys(text);
    }

    public void clickSearchButton() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public void searchFor(String query) {
        enterSearchText(query);
        clickSearchButton();
    }

    public boolean isMainPageDisplayed() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(wikiLogo));
        try {
            wait.until(ExpectedConditions.visibilityOf(link));
            return link.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void goToMainPage() {
        wait.until(ExpectedConditions.elementToBeClickable(mainPageLink)).click();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
