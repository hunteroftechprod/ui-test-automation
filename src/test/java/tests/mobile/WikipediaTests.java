package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.mobile.ArticlePage;
import pages.mobile.HomePage;
import pages.mobile.SearchPage;
import utils.DriverFactory;
import utils.FailureArtifacts;

public class WikipediaTests {
    private AndroidDriver driver;
    private HomePage home;
    @BeforeMethod public void setUp() throws Exception {
        driver = DriverFactory.android();
        home = new HomePage(driver).ready();
    }
    @AfterMethod(alwaysRun = true) public void tearDown(ITestResult result) {
        if (driver != null) {
            try { FailureArtifacts.capture(driver, result); }
            finally { try { driver.quit(); } finally { driver = null; } }
        }
    }
    @DataProvider(name = "articles") public Object[][] articles() {
        return new Object[][]{{"Alan Turing"}, {"Albert Einstein"}};
    }
    @Test(description = "MOB-01: Home screen exposes Wikipedia search")
    public void homeShowsSearch() {
        Assert.assertTrue(home.searchVisible(), "Search is not visible on the home screen");
    }
    @Test(dataProvider = "articles", description = "MOB-02: Search returns the exact article")
    public void searchReturnsExpectedArticle(String title) {
        SearchPage search = home.openSearch().search(title);
        Assert.assertEquals(search.query(), title, "Incorrect query in search field");
        Assert.assertEquals(search.resultTitle(title), title, "Expected result not displayed");
    }
    @Test(dataProvider = "articles", description = "MOB-03: Open a result and validate the article title")
    public void openArticleAndCheckTitle(String title) {
        ArticlePage article = home.openSearch().search(title).openResult(title);
        Assert.assertTrue(article.articleVisible(), "Article WebView not displayed");
        Assert.assertEquals(article.title(title), title, "Incorrect article title");
        article.closeTab();
    }
}
