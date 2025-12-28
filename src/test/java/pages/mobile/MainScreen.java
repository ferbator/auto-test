package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainScreen {

    private final WebDriverWait wait;

    private static final AppiumBy SEARCH_CONTAINER =
            (AppiumBy) AppiumBy.id("org.wikipedia:id/search_container");

    private static final AppiumBy SEARCH_INPUT =
            (AppiumBy) AppiumBy.id("org.wikipedia:id/search_src_text");

    public MainScreen(AndroidDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isMainPageDisplayed() {
        try {
            WebElement searchContainer = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(SEARCH_CONTAINER)
            );
            return searchContainer.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void searchFor(String query) {
        WebElement searchContainer = wait.until(
                ExpectedConditions.elementToBeClickable(SEARCH_CONTAINER)
        );
        searchContainer.click();

        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT)
        );

        searchInput.clear();
        searchInput.sendKeys(query);
    }
}
