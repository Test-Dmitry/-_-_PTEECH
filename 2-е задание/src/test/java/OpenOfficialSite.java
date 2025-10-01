import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class OpenOfficialSite {
    static Playwright playwright;

    @BeforeAll
    static void setUp() {
        playwright = Playwright.create();
    }

    @AfterAll
    static void tearDown() {
        if (playwright != null) {
            playwright.close();
        }
    }

    @Test
    void testTitleInChromium() {
        runTestInBrowser(playwright.chromium(), "Chromium");
    }

    @Test
    void testTitleInFirefox() {
        runTestInBrowser(playwright.firefox(), "Firefox");
    }

    // Если нужно добавить WebKit:
    // @Test
    // void testTitleInWebkit() {
    //     runTestInBrowser(playwright.webkit(), "Webkit");
    // }

    private void runTestInBrowser(BrowserType browserType, String browserName) {
        try (Browser browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false))) {
            Page page = browser.newPage();
            page.navigate("https://playwright.dev");
            String actualTitle = page.title();
            System.out.println(browserName + " title: " + actualTitle);
            System.out.println(browserName + " url: " + page.url());
            Assertions.assertTrue(actualTitle.contains("Playwright"),
                    "Title does not contain 'Playwright' in browser: " + browserName);
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ignored) {
            }
        }
    }
}