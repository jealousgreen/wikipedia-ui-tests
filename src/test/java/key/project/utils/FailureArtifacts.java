package key.project.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FailureArtifacts {
    private FailureArtifacts() {
    }

    public static void capture(WebDriver driver, ITestResult result) {
        if (driver == null || result.isSuccess()) {
            return;
        }
        try {
            Path folder = Path.of("target", "failure-artifacts");
            Files.createDirectories(folder);
            String name = result.getTestClass().getRealClass().getSimpleName()
                    + "-" + result.getMethod().getMethodName()
                    + "-" + System.currentTimeMillis();
            if (driver instanceof TakesScreenshot) {
                Files.write(folder.resolve(name + ".png"),
                        ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
            }
            Files.writeString(folder.resolve(name + ".txt"),
                    driver.getPageSource(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            System.err.println("Cannot save failure artifacts: " + e.getMessage());
        }
    }
}
