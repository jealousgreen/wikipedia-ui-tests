package key.project.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import key.project.driver.DriverFactory;
import key.project.pages.mobile.ArticleScreen;
import key.project.pages.mobile.HomePage;
import key.project.pages.mobile.SearchPage;
import key.project.utils.FailureArtifacts;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class WikipediaMobileTest {
    private AndroidDriver driver;
    private HomePage home;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        driver = DriverFactory.android();
        home = new HomePage(driver);
    }

    @Test(groups = "mobile", description = "Home screen displays main navigation")
    public void homeScreen() {
        Assert.assertTrue(home.hasHomeTab(), "Home tab is missing");
        Assert.assertTrue(home.hasSavedTab(), "Saved tab is missing");
        Assert.assertTrue(home.hasSearch(), "Search tab is missing");
    }

    @DataProvider(name = "mobileArticles")
    public Object[][] mobileArticles() {
        return new Object[][] { {"Earth"}, {"Moon"} };
    }

    @Test(groups = "mobile", dataProvider = "mobileArticles",
            description = "Search returns the expected article")
    public void searchArticle(String title) {
        SearchPage search = home.openSearch().enterQuery(title);
        Assert.assertEquals(search.resultTitle(title), title);
    }

    @Test(groups = "mobile", description = "Opening the search result displays the article title")
    public void openArticle() {
        ArticleScreen article = home.openSearch().enterQuery("Earth").openResult("Earth");
        Assert.assertEquals(article.waitForTitle("Earth"), "Earth");
        Assert.assertTrue(article.hasArticleContent(), "Article content is not visible");
    }

    @Test(groups = "mobile", description = "Changing the search query updates the results")
    public void replaceSearchQuery() {
        SearchPage search = home.openSearch().enterQuery("Earth");
        Assert.assertEquals(search.resultTitle("Earth"), "Earth");
        search.enterQuery("Moon");
        Assert.assertEquals(search.resultTitle("Moon"), "Moon");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            try {
                FailureArtifacts.capture(driver, result);
            } finally {
                driver.quit();
                driver = null;
            }
        }
    }
}
