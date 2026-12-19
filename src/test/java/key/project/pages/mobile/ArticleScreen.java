package key.project.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ArticleScreen extends MobilePage {
    private static final By TITLE = id("view_page_title_text");
    private static final By ALTERNATIVE_TITLE = id("view_page_title");
    private static final By WEB_VIEW = By.className("android.webkit.WebView");
    private static final By SEARCH_INPUT = id("search_src_text");

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    public String waitForTitle(String expected) {
        By accessibleTitle = By.xpath("//android.webkit.WebView//*[@text='" +
                expected + "' or @content-desc='" + expected + "']");
        return wait.until(d -> {
            // Search results are not an opened article.
            if (findVisible(SEARCH_INPUT) != null) {
                return null;
            }
            WebElement title = findVisible(TITLE, ALTERNATIVE_TITLE);
            if (title != null && expected.equalsIgnoreCase(title.getText().trim())) {
                return title.getText().trim();
            }
            if (findVisible(WEB_VIEW) != null) {
                WebElement heading = findVisible(accessibleTitle);
                if (heading != null) {
                    String text = heading.getText();
                    return text.isBlank() ? heading.getAttribute("content-desc") : text.trim();
                }
            }
            return null;
        });
    }

    public boolean hasArticleContent() {
        return visible(WEB_VIEW).isDisplayed();
    }
}
