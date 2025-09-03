package com.serenitydojo.playwright.toolshop.fixtures;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

public abstract class PlaywrightCucumberFixtures {
    protected static ThreadLocal<Playwright> playwright
            = ThreadLocal.withInitial(() -> {
                Playwright playwright = Playwright.create();
                playwright.selectors().setTestIdAttribute("data-test");
                return playwright;
            }
    );

    protected static ThreadLocal<Browser> browser = ThreadLocal.withInitial(() ->
                playwright.get().chromium().launch(
                        new BrowserType.LaunchOptions().setHeadless(true)//false
                )
    );

    protected BrowserContext browserContext;
    protected Page page;

    @BeforeEach
    public void invokeBrowser() {
        System.out.println("invokeBrowser");
        browserContext = browser.get()  .newContext();
        page = browserContext.newPage();

    }

    @AfterEach
    public void closeContext() {
        System.out.println("closeContext");
        browserContext.close();
    }

    @AfterAll
    public static void closeBrowser() {
        System.out.println("closeBrowser");
        browser.get().close();
        browser.remove();

        playwright.get().close();
        playwright.remove();
    }


}
