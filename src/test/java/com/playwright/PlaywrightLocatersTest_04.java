package com.playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.junit.jupiter.api.*;

import java.util.List;

public class PlaywrightLocatersTest_04 {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext browserContext;
    Page page;

    @BeforeAll
    public static void browserInit() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        browserContext = browser.newContext();
    }

    @BeforeEach
    public void invokeBrowser() {
        page = browserContext.newPage();
    }

    @DisplayName("Working with Collections")
    @Test
    public void usingCollection() {
        page.navigate("https://practicesoftwaretesting.com/");
        page.waitForSelector("[data-test='product-name']");
        int cardCount = page.locator(".card").count();
        System.out.println("Card Count: " + cardCount);

        List<String> allProducts_1 = page.locator("[data-test='product-name']").allTextContents();
        System.out.println("-------------List Of Product Codes Page 1-------------");
        for (String productName_1 : allProducts_1) {
            System.out.println(productName_1);
        }
        page.locator("a[aria-label='Page-2']").click();
        page.waitForLoadState(LoadState.NETWORKIDLE);
        page.waitForSelector("[data-test='product-name']");
        List<String> allProducts_2 = page.locator("[data-test='product-name']").allTextContents();
        System.out.println("-------------List Of Product Codes Page 2 -------------");
        for (String productName_2 : allProducts_2) {
            System.out.println(productName_2);
        }
        String firstProductOnPage2 = allProducts_2.get(0);
        page.locator("a[aria-label='Page-3']").click();
        page.waitForSelector("[data-test='product-name']:has-text('" + firstProductOnPage2 + "')",
                new Page.WaitForSelectorOptions().setState(WaitForSelectorState.DETACHED));
        page.waitForSelector("[data-test='product-name']");
        List<String> allProducts_3 = page.locator("[data-test='product-name']").allTextContents();
        System.out.println("-------------List Of Product Codes Page 2 -------------");
        for (String productName_3 : allProducts_3) {
            System.out.println(productName_3);
        }
    }

    @AfterAll
    public static void closeBrowser() {
        browser.close();
        playwright.close();
    }
}
