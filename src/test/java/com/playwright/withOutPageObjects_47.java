package com.playwright;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import org.assertj.core.api.Assertions;

import java.util.List;

public class withOutPageObjects_47 {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext browserContext;
    Page page;

    @BeforeAll
    static void initBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    }


    @BeforeEach
    void invokeBrowser() {
        browserContext = browser.newContext();
        page = browserContext.newPage();
        page.navigate("https://practicesoftwaretesting.com/");
    }

    @Test
    void searchComponents() {
        searchComponent searchComponent = new searchComponent(page);
        searchComponent.searchBy("tape");

        List<String> productnames = searchComponent.getProductNames();
        Assertions.assertThat(productnames).contains("Tape Measure 7.5m", "Measuring Tape", "Tape Measure 5m");

        for (String productname : productnames)
            System.out.println(productname);

    }

    @AfterAll
    static void closeBrowser() {
        browser.close();
        playwright.close();
    }


}
