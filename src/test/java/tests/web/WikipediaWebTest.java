package tests.web;

import conf.TestConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.ArticlePage;
import pages.web.MainPage;
import pages.web.SearchPage;

import java.time.Duration;

public class WikipediaWebTest {

    private WebDriver driver;

    private MainPage mainPage;
    private ArticlePage articlePage;
    private SearchPage searchPage;

    private static final String RU_MAIN_PAGE = TestConfig.getRuBaseUrl();

    @DataProvider(name = "searchQueries")
    public Object[][] searchQueries() {
        return new Object[][]{
                {"Вомбат"},
                {"it"},
                {"Java"},
                {"selenium"}
        };
    }


    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        mainPage = new MainPage(driver);
        articlePage = new ArticlePage(driver);
        searchPage = new SearchPage(driver);
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(priority = 1)
    public void mainPageTitleShouldBeCorrect() {
        driver.get(RU_MAIN_PAGE);

        String title = mainPage.getPageTitle();

        Assert.assertTrue(
                title.contains("Википедия"),
                "Заголовок должен содержать 'Википедия'. Фактический: " + title
        );

        Assert.assertTrue(
                mainPage.isMainPageDisplayed(),
                "Главная страница не отображается"
        );
    }

    @Test(dataProvider = "searchQueries", priority = 2)
    public void searchShouldOpenArticleOrSearchPage(String query) {

        driver.get(RU_MAIN_PAGE);

        mainPage.searchFor(query);

        String heading = articlePage.getHeadingText();

        if (!heading.isEmpty()) {
            Assert.assertTrue(
                    articlePage.clickFirstLink(),
                    "Контент статьи не отображается для запроса: " + query
            );
            return;
        }

        int resultsCount = searchPage.getSearchResultsCount();

        Assert.assertTrue(
                resultsCount >= 0,
                "Некорректное количество результатов для запроса: " + query
        );

        if (resultsCount > 0) {
            searchPage.clickFirstSearchResult();

            Assert.assertTrue(
                    articlePage.clickFirstLink(),
                    "Контент статьи не отображается после перехода из результатов для: " + query
            );
        }
    }


    @Test(priority = 3)
    public void shouldReturnToMainPage() {
        driver.get(RU_MAIN_PAGE);

        mainPage.searchFor("Тестирование программного обеспечения");
        mainPage.goToMainPage();

        Assert.assertTrue(
                mainPage.isMainPageDisplayed(),
                "Главная страница не отобразилась после возврата"
        );
    }
}
