package com.playwright;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

import java.util.Arrays;

public class ASimplePlaywrightTest_01 {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext browserContext;
    Page page;


    @BeforeAll
    public static void setUpBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
        );
        browserContext = browser.newContext();
    }
    @BeforeEach
    public void setUp(){
        page = browserContext.newPage();
    }
    @Test
    void shouldShowPageTitle() {
        page.navigate("https://practicesoftwaretesting.com/");
        String title = page.title();
        Assertions.assertTrue(title.contains("Practice Software Testing - Toolshop - v5.0"));
        System.out.println(title);
    }

    @Test
    void searchByKeyword() {
        page.navigate("https://practicesoftwaretesting.com/");
        page.locator("[placeholder=Search]").fill("Pliers");
        page.locator("button:has-text('Search')").click();
        int matchingCount = page.locator(".card").count();
        System.out.println(matchingCount);
        Assertions.assertTrue(matchingCount > 0);
    }

    @AfterAll
    public static void tearDown() {
        browser.close();
        playwright.close();
    }
}
