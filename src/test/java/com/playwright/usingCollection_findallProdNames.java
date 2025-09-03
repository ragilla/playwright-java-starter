package com.playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.junit.jupiter.api.*;

import java.util.List;

public class usingCollection_findallProdNames {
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

    @DisplayName("Working with Collections to print all product codes in each page")
    @Test
    public void usingCollection() {
        page.navigate("https://practicesoftwaretesting.com/");
        page.waitForSelector("[data-test='product-name']");

        int currentPage = 1;

        while (true) {
            System.out.println("-------------List Of Product Codes Page " + currentPage + "-------------");
            List<String> productNames = page.locator("[data-test='product-name']").allTextContents();

            for (String name : productNames) {
                System.out.println(name);
            }

            // Try to find next page button
            currentPage++;
            Locator nextPageLink = page.locator("a[aria-label='Page-" + currentPage + "']");

            if (nextPageLink.count() == 0) {
                break; // No more pages
            }

            // Capture old product name to wait for change
            String firstOldProduct = productNames.get(0);

            // Click next page
            nextPageLink.click();

            // Wait until old product disappears to confirm new page is loaded
            page.waitForSelector("[data-test='product-name']:has-text('" + firstOldProduct + "')",
                    new Page.WaitForSelectorOptions().setState(WaitForSelectorState.DETACHED));
        }
    }


    @AfterAll
    public static void closeBrowser() {
        browser.close();
        playwright.close();
    }
}
