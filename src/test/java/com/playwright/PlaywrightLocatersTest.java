package com.playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.junit.jupiter.api.*;

public class PlaywrightLocatersTest {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext browserContext;
    Page page;

    @BeforeAll
    public static void setUpBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        browserContext = browser.newContext();
    }

    @BeforeEach
    public void invokeBrowser() {
        page = browserContext.newPage();
    }

    @DisplayName("Locating an element by text contents")
    @Test
    void locatingelementByText() {
        page.navigate("https://practicesoftwaretesting.com/");
        page.getByText("Bolt Cutters").click();
        PlaywrightAssertions.assertThat(page.getByText("MightyCraft Hardware")).isVisible();
    }

    @DisplayName("Locating an element by alt text")
    @Test
    void locatingelementByAltText() {
        page.navigate("https://practicesoftwaretesting.com/");
        page.getByAltText("Combination Pliers").click();
        PlaywrightAssertions.assertThat(page.getByText("ForgeFlex Tools")).isVisible();
    }

    @DisplayName("Locating an element by title")
    @Test
    void locatingelementByTitle() {
        page.navigate("https://practicesoftwaretesting.com/");
        page.getByAltText("Combination Pliers").click();
        page.getByTitle("Practice Software Testing - Toolshop").click();
    }

    @AfterAll
    public static void tearDown() {
        browser.close();
        playwright.close();
    }


}
