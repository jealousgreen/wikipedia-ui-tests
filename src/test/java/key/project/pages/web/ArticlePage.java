package key.project.pages.web;

import key.project.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ArticlePage {
    private static final By HEADING = By.id("firstHeading");
    private static final By CONTENT = By.id("mw-content-text");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ArticlePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(Config.getInt("web.timeout.seconds")));
    }

    public ArticlePage open(String articlePath) {
        driver.get(Config.get("web.english.url") + "/wiki/" + articlePath);
        return this;
    }

    public String waitForHeading(String expected) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(HEADING, expected));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(HEADING)).getText();
    }

    public boolean hasContent() {
        WebElement content = wait.until(ExpectedConditions.visibilityOfElementLocated(CONTENT));
        return !content.getText().isBlank();
    }

    public void followArticleLink(String articlePath) {
        By link = By.cssSelector(
                "#mw-content-text a[title='" + articlePath + "'], " +
                        "#mw-content-text a[href$='/" + articlePath + "']"
        );

        wait.until(ExpectedConditions.elementToBeClickable(link)).click();
    }

    public String waitForHost(String host) {
        wait.until(d -> java.net.URI.create(d.getCurrentUrl()).getHost().equalsIgnoreCase(host));
        return java.net.URI.create(driver.getCurrentUrl()).getHost();
    }
}
