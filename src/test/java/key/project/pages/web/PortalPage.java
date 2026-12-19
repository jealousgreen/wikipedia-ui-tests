package key.project.pages.web;

import key.project.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PortalPage {
    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By SEARCH_LANGUAGE = By.id("searchLanguage");
    private static final By ENGLISH_LINK = By.id("js-link-box-en");
    private static final By SPANISH_LINK = By.id("js-link-box-es");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public PortalPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(Config.getInt("web.timeout.seconds")));
    }

    public PortalPage open() {
        driver.get(Config.get("web.url"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        return this;
    }

    public boolean hasSearch() {
        return wait.until(ExpectedConditions.elementToBeClickable(SEARCH_INPUT)).isDisplayed();
    }

    public boolean hasEnglishLink() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ENGLISH_LINK)).isDisplayed();
    }

    public void search(String query) {
        new Select(wait.until(ExpectedConditions.presenceOfElementLocated(SEARCH_LANGUAGE)))
                .selectByValue("en");
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(SEARCH_INPUT));
        input.clear();
        input.sendKeys(query, org.openqa.selenium.Keys.ENTER);
    }

    public void openEnglish() {
        wait.until(ExpectedConditions.elementToBeClickable(ENGLISH_LINK)).click();
    }

    public void openSpanish() {
        wait.until(ExpectedConditions.elementToBeClickable(SPANISH_LINK)).click();
    }
}
