package com.playwright;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MakingAssertions_30 {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext browserContext;
    Page page;

    @BeforeAll
    public static void initBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        browserContext = browser.newContext();
    }

    @BeforeEach
    public void launchBrowser() {
        page = browserContext.newPage();
    }

    @DisplayName("Working with Assertions")
    @Test
    void assertionsTest() {
        page.navigate("https://practicesoftwaretesting.com/contact");
        Locator firstName = page.getByLabel("First name");
        firstName.fill("Munindhar");

        assertThat(firstName).hasValue("Munindhar");
        assertThat(firstName).not().isDisabled();
        assertThat(firstName).isVisible();
        assertThat(firstName).isEnabled();

    }

    @AfterAll
    public static void closeBrowser() {
        browser.close();
        playwright.close();
    }
}
