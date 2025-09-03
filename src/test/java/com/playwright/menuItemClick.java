package com.playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import org.junit.jupiter.api.*;

public class menuItemClick {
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

    @DisplayName("Click on the Menu Item")
    @Test
    public void clickOnMenuItem() {
        page.navigate("https://practicesoftwaretesting.com/");
        page.waitForLoadState(LoadState.NETWORKIDLE);
        page.getByRole(AriaRole.MENUBAR, new Page.GetByRoleOptions().setName("Main menu")).getByText("Contact").click();
        page.pause();
    }


    @AfterAll
    public static void tearDown() {
        browser.close();
        playwright.close();

    }
}
