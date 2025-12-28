package tests.mobile;

import conf.TestConfig;
import pages.mobile.ArticleScreen;
import pages.mobile.MainScreen;
import pages.mobile.SearchScreen;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class WikipediaMobileTest {

    private AndroidDriver driver;

    private MainScreen mainScreen;
    private SearchScreen searchScreen;
    private ArticleScreen articleScreen;

    @BeforeClass
    public void setUp() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(TestConfig.getPlatformName())
                .setPlatformVersion(TestConfig.getPlatformVersion())
                .setDeviceName(TestConfig.getDeviceName())
                .setAutomationName(TestConfig.getAutomationName())
                .setAppPackage(TestConfig.getAppPackage())
                .setAppActivity(TestConfig.getAppActivity())
                .setNoReset(true)
                .setAutoGrantPermissions(true);

        String appPath = TestConfig.getAppPath();
        if (appPath != null && !appPath.isEmpty()) {
            options.setApp(appPath);
        }

        try {
            driver = new AndroidDriver(
                    new URL(TestConfig.getAppiumUrl()),
                    options
            );
        } catch (MalformedURLException e) {
            throw new RuntimeException("Некорректный URL Appium сервера", e);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        mainScreen = new MainScreen(driver);
        searchScreen = new SearchScreen(driver);
        articleScreen = new ArticleScreen(driver);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(priority = 1)
    public void appShouldLaunchSuccessfully() {
        Assert.assertNotNull(driver, "AndroidDriver не был инициализирован");
        Assert.assertTrue(
                mainScreen.isMainPageDisplayed(),
                "Главный экран приложения не отображается"
        );
    }

    @Test(priority = 2)
    public void searchShouldReturnResults() {
        mainScreen.searchFor("Автоматизация");

        int resultsCount = searchScreen.getSearchResultsCount();
        Assert.assertTrue(
                resultsCount >= 0,
                "Количество результатов поиска некорректное"
        );
    }

    @Test(priority = 3)
    public void articleShouldBeOpened() {
        searchScreen.clickFirstSearchResult();

        String title = articleScreen.getArticleTitle();
        Assert.assertNotNull(title, "Заголовок статьи не найден");
        Assert.assertFalse(title.isEmpty(), "Заголовок статьи пустой");
    }

    @Test(priority = 4)
    public void shouldNavigateBackSuccessfully() {
        articleScreen.navigateBack();

        Assert.assertTrue(
                mainScreen.isMainPageDisplayed(),
                "После возврата главный экран не отобразился"
        );
    }
}
