package com.playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.*;

public class PlaywrightLocatersTest_03 {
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
    public void invokeBrowser() {
        page = browserContext.newPage();
    }

    // this will not work - a sample code
//    @DisplayName("Role Base Locators")
//    @Test
//   public void roleBasedLocators() {
//      page.navigate("https://practicesoftwaretesting.com/");
//      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
//       //page.pause();
//   }

    @DisplayName("Using TestIDs")
    @Test
    public void usingTestIds() {
        page.navigate("https://practicesoftwaretesting.com/");
        page.getByPlaceholder("Search").fill("Pliers");

        playwright.selectors().setTestIdAttribute("data-test");
        page.getByTestId("search-submit").click();

    }

    @AfterAll
    public static void closeBrowser() {
        browser.close();
        playwright.close();

    }

}
