package key.project.tests.web;

import key.project.driver.DriverFactory;
import key.project.pages.web.ArticlePage;
import key.project.pages.web.PortalPage;
import key.project.utils.FailureArtifacts;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class WikipediaWebTest {
    private WebDriver driver;
    private PortalPage portal;
    private ArticlePage article;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverFactory.chrome();
        portal = new PortalPage(driver);
        article = new ArticlePage(driver);
    }

    @Test(groups = "web", description = "Portal displays the search field and English link")
    public void portalElementsAreVisible() {
        portal.open();
        Assert.assertTrue(portal.hasSearch(), "Search field is missing");
        Assert.assertTrue(portal.hasEnglishLink(), "English link is missing");
    }

    @Test(groups = "web", description = "English link opens English Wikipedia")
    public void englishNavigation() {
        portal.open().openEnglish();
        Assert.assertEquals(article.waitForHost("en.wikipedia.org"), "en.wikipedia.org");
        Assert.assertTrue(article.hasContent(), "English page content is missing");
    }

    @Test(groups = "web", description = "Spanish link opens Spanish Wikipedia")
    public void spanishNavigation() {
        portal.open().openSpanish();
        Assert.assertEquals(article.waitForHost("es.wikipedia.org"), "es.wikipedia.org");
        Assert.assertTrue(article.hasContent(), "Spanish page content is missing");
    }

    @DataProvider(name = "articles")
    public Object[][] articles() {
        return new Object[][] { {"Earth"}, {"Moon"} };
    }

    @Test(groups = "web", dataProvider = "articles",
            description = "Exact article search opens a matching article")
    public void articleSearch(String query) {
        portal.open().search(query);
        Assert.assertEquals(article.waitForHeading(query), query);
        Assert.assertTrue(article.hasContent(), "Article content is empty");
    }

    @Test(groups = "web", description = "Internal article link opens the linked article")
    public void internalArticleNavigation() {
        article.open("Moon");
        Assert.assertEquals(article.waitForHeading("Moon"), "Moon");
        article.followArticleLink("Earth");
        Assert.assertEquals(article.waitForHeading("Earth"), "Earth");
        Assert.assertTrue(article.hasContent());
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
