package utils;

import com.microsoft.playwright.Page;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Saves a PNG of the page when a test fails. */
public final class ScreenshotUtil {
    private ScreenshotUtil() { }

    public static void saveFailureScreenshot(Page page, String testName) {
        try {
            Path directory = Paths.get("reports", "screenshots");
            Files.createDirectories(directory);
            String safeName = testName.replaceAll("[^A-Za-z0-9._-]", "_");
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(directory.resolve(safeName + ".png"))
                    .setFullPage(true));
        } catch (Exception exception) {
            System.err.println("Could not save failure screenshot: " + exception.getMessage());
        }
    }
}
