package com.playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class WaitingElementApperDiapper_35 {
    public static Playwright playwright;
    public static Browser browser;
    public static BrowserContext browserContext;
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
    void WaitingForElementsToAppearAndDisappear() {
        page.getByText("Bolt Cutters").click();
        page.getByText("Add to cart").click();

        assertThat(page.getByRole(AriaRole.ALERT)).isVisible();
        assertThat(page.getByRole(AriaRole.ALERT)).hasText(" Product added to shopping cart. ");

        page.waitForCondition(() -> page.getByRole(AriaRole.ALERT).isHidden());

//        String alertMessage = page.getByRole(AriaRole.ALERT).innerText();
//        System.out.println(alertMessage);

    }
    @Test
    void shouldUpdateItemCount() {
        page.getByText("Bolt Cutters").click();
        page.getByText("Add to cart").click();

        //inter change below statements to run the code.
//        page.waitForCondition( () -> page.getByTestId("cart-quantity").textContent().equals("1"));
        page.waitForSelector("[data-test='cart-quantity']:has-text('1')");

    }


    @AfterAll
    static void closeBrowser() {
        browser.close();
        playwright.close();

    }
}
