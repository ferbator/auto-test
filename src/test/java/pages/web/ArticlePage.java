package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ArticlePage {

    private final WebDriverWait wait;

    private final By heading = By.id("firstHeading");
    private final By firstLink = By.id("mw-content-text");

    public ArticlePage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public String getHeadingText() {
        WebElement h = wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
        return h.getText();
    }

    public Boolean clickFirstLink() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(firstLink));
        return link.isDisplayed();
    }
}
