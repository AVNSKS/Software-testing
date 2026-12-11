package base;

import com.microsoft.playwright.*;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.TodoPage;
import utils.ScreenshotUtil;

import java.nio.file.Paths;

/** Shared browser setup and cleanup for each isolated test. */
public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    protected TodoPage todoPage;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        context = browser.newContext();
        // A fresh browser context has isolated storage, so every test starts clean.
        page = context.newPage();
        todoPage = new TodoPage(page);
        todoPage.open();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE && page != null) {
            ScreenshotUtil.saveFailureScreenshot(page, result.getName());
        }
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
