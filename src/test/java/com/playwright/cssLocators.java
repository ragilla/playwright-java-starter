package com.playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.LoadState;
import org.junit.jupiter.api.*;

import java.util.List;

public class cssLocators {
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

    @DisplayName("Using CSS selectors")
    @Test
    public void usingcssSelectors() {
        page.navigate("https://practicesoftwaretesting.com/contact");
        page.locator("#first_name").fill("Munindhar");
        PlaywrightAssertions.assertThat(page.locator("#first_name")).hasValue("Munindhar");
        page.locator("[placeholder='Your last name *']").fill("Ragilla");
        PlaywrightAssertions.assertThat(page.locator("#last_name")).hasValue("Ragilla");
        page.locator(".btnSubmit").click();
        page.waitForLoadState(LoadState.NETWORKIDLE);
        List<String> alertMessages = page.locator(".alert").allTextContents();
        for (String alertMsg : alertMessages)
            System.out.println(alertMsg);
    }

    @AfterAll
    public static void tearDown() {
        browser.close();
        playwright.close();
    }
}
