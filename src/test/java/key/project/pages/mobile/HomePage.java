package key.project.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class HomePage extends MobilePage {
    private static final By HOME_TAB = By.xpath("//*[@text='Home' or @content-desc='Home']");
    private static final By SAVED_TAB = By.xpath("//*[@text='Saved' or @content-desc='Saved']");
    private static final By SEARCH_TAB = By.xpath("//*[@text='Search' or @content-desc='Search']");
    private static final By LEGACY_SEARCH = AppiumBy.accessibilityId("Search Wikipedia");
    private static final By SEARCH_CONTAINER = id("search_container");

    public HomePage(AndroidDriver driver) {
        super(driver);
    }

    public boolean hasHomeTab() {
        return visible(HOME_TAB).isDisplayed();
    }

    public boolean hasSavedTab() {
        return visible(SAVED_TAB).isDisplayed();
    }

    public boolean hasSearch() {
        return visible(SEARCH_TAB, LEGACY_SEARCH, SEARCH_CONTAINER).isDisplayed();
    }

    public SearchPage openSearch() {
        visible(SEARCH_TAB, LEGACY_SEARCH, SEARCH_CONTAINER).click();
        SearchPage search = new SearchPage(driver);
        search.openInputIfNeeded();
        return search;
    }
}
