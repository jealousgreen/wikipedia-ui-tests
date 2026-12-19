package key.project.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SearchPage extends MobilePage {
    private static final By INPUT_ID = id("search_src_text");
    private static final By EDIT_TEXT = By.className("android.widget.EditText");
    private static final By SEARCH_PROMPT = By.xpath(
            "//*[@text='Search Wikipedia' or @content-desc='Search Wikipedia']");
    private static final By SEARCH_CONTAINER = id("search_container");

    public SearchPage(AndroidDriver driver) {
        super(driver);
    }

    public void openInputIfNeeded() {
        WebElement element = visible(INPUT_ID, EDIT_TEXT, SEARCH_PROMPT, SEARCH_CONTAINER);
        String resourceId = element.getAttribute("resource-id");
        if (!"android.widget.EditText".equals(element.getAttribute("class"))
                && (resourceId == null || !resourceId.endsWith(":id/search_src_text"))) {
            element.click();
        }
        visible(INPUT_ID, EDIT_TEXT);
    }

    public SearchPage enterQuery(String query) {
        WebElement input = visible(INPUT_ID, EDIT_TEXT);
        input.click();
        input.clear();
        input.sendKeys(query);
        return this;
    }

    private WebElement exactResult(String title) {
        // Test data uses simple English article titles.
        By titleWithId = By.xpath("//*[@resource-id='" +
                key.project.config.Config.get("mobile.app.package") +
                ":id/page_list_item_title' and @text='" + title + "']");
        By titleFallback = By.xpath("//*[@text='" + title +
                "' and not(contains(@class,'EditText')) and " +
                "not(contains(@resource-id,'search_src_text'))]");
        return visible(titleWithId, titleFallback);
    }

    public String resultTitle(String title) {
        return exactResult(title).getText();
    }

    public ArticleScreen openResult(String title) {
        exactResult(title).click();
        return new ArticleScreen(driver);
    }
}
