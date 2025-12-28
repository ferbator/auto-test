package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchResultsLinks = By.cssSelector("div.mw-search-result-heading a");
    private final By searchResultItems = By.cssSelector("ul.mw-search-results li");
    private final By noResultsMessage = By.cssSelector(".mw-search-nonefound");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public int getSearchResultsCount() {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(searchResultsLinks),
                    ExpectedConditions.presenceOfAllElementsLocatedBy(searchResultItems),
                    ExpectedConditions.visibilityOfElementLocated(noResultsMessage)
            ));

            List<WebElement> links = driver.findElements(searchResultsLinks);
            if (!links.isEmpty()) {
                return links.size();
            }

            List<WebElement> items = driver.findElements(searchResultItems);
            if (!items.isEmpty()) {
                return items.size();
            }

            return 0;
        } catch (Exception e) {
            return 0;
        }
    }

    public void clickFirstSearchResult() {
        try {
            List<WebElement> links = driver.findElements(searchResultsLinks);
            if (!links.isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(links.get(0))).click();
                return;
            }

            List<WebElement> items = driver.findElements(searchResultItems);
            if (!items.isEmpty()) {
                WebElement firstLink = items
                        .get(0)
                        .findElement(By.cssSelector("a"));

                wait.until(ExpectedConditions.elementToBeClickable(firstLink)).click();
            }
        } catch (Exception e) {
            throw new RuntimeException("Не удалось кликнуть на первый результат поиска", e);
        }
    }
}
