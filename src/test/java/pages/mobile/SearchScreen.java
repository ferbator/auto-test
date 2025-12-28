package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchScreen {

    private final WebDriverWait wait;

    private final By searchResults = AppiumBy.id("org.wikipedia:id/page_list_item_title");

    public SearchScreen(AndroidDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int getSearchResultsCount() {
        try {
            List<WebElement> results = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(searchResults));
            return results.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void clickFirstSearchResult() {
        try {
            WebElement firstResult = wait.until(ExpectedConditions.elementToBeClickable(searchResults));
            firstResult.click();
        } catch (Exception e) {
            System.out.println("Не удалось кликнуть на первый результат: " + e.getMessage());
        }
    }

}
