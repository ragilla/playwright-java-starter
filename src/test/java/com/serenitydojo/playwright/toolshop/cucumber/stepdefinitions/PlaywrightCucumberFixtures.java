package com.serenitydojo.playwright.toolshop.cucumber.stepdefinitions;

import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;


public class PlaywrightCucumberFixtures {
    private static final ThreadLocal<Playwright> playwright
            = ThreadLocal.withInitial(() -> {
                Playwright playwright = Playwright.create();
                playwright.selectors().setTestIdAttribute("data-test");
                return playwright;
            }
    );

    private static final ThreadLocal<Browser> browser = ThreadLocal.withInitial(() ->
            playwright.get().chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            )
    );

    private static final ThreadLocal<BrowserContext> browserContext = new ThreadLocal<>();
    private static final ThreadLocal<Page> page = new ThreadLocal<>();

    public static BrowserContext getBrowserContext() {
        return browserContext.get();
    }

    @Before(order = 100)
    public void invokeBrowser() {
        browserContext.set(browser.get().newContext());
        page.set(browserContext.get().newPage());

    }

    @After
    public void closeContext() {
        browserContext.get().close();
    }

    @AfterAll
    public static void closeBrowser() {
        browser.get().close();
        browser.remove();

        playwright.get().close();
        playwright.remove();
    }

    public static Page getPage() {
        return page.get();
    }

}
