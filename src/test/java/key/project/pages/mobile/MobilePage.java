package key.project.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import key.project.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

abstract class MobilePage {
    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected MobilePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(Config.getInt("mobile.timeout.seconds")));
    }

    protected static By id(String name) {
        return By.id(Config.get("mobile.app.package") + ":id/" + name);
    }

    protected WebElement visible(By... locators) {
        return wait.until(d -> findVisible(locators));
    }

    protected WebElement findVisible(By... locators) {
        for (By locator : locators) {
            for (WebElement element : driver.findElements(locator)) {
                try {
                    if (element.isDisplayed()) {
                        return element;
                    }
                } catch (StaleElementReferenceException ignored) {
                    // The view was refreshed; the next wait iteration will find it again.
                }
            }
        }
        return null;
    }
}
