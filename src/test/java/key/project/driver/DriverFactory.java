package key.project.driver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import key.project.config.Config;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.net.URI;
import java.net.MalformedURLException;
import java.time.Duration;

public final class DriverFactory {
    private DriverFactory() {
    }

    public static ChromeDriver chrome() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000", "--lang=en-US");
        if (Config.getBoolean("web.headless")) {
            options.addArguments("--headless=new");
        }
        ChromeDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        return driver;
    }

    public static AndroidDriver android() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("mobile.device.name"))
                .setUdid(Config.get("mobile.udid"))
                .setAppPackage(Config.get("mobile.app.package"))
                .setAppActivity(Config.get("mobile.app.activity"))
                .setNoReset(true);
        options.setCapability("appium:forceAppLaunch", true);
        options.setCapability("appium:shouldTerminateApp", true);
        return new AndroidDriver(
                URI.create(Config.get("mobile.server.url")).toURL(), options);
    }
}
