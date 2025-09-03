package com.playwright;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

    public class PlaywrightLocatersTest_02 {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext browserContext;
    Page page;

    @BeforeAll
    public static void openBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        browserContext = browser.newContext();
    }

    @BeforeEach
    public void invokeBrowser() {
        page = browserContext.newPage();
    }

    @DisplayName("Using Labels and Placeholders")
    @Test
    void locateByPlaceholder() {
        page.navigate("https://practicesoftwaretesting.com/");
        page.getByPlaceholder("Search").fill("Pliers");
        page.locator("[data-test='search-submit']").click();

    }

    @AfterAll
    public static void tearDown() {
        browser.close();
        playwright.close();
    }

}
