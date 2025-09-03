package com.playwright;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import org.assertj.core.api.Assertions;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class WaitingAPIresponces_36 {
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

    }
    // THIS CODE IS NOT WORKING
    @DisplayName("sort By desending price - Making API calls - Using wait")
    @Test
    void sortByDesendintOrder() {
        page.navigate("https://practicesoftwaretesting.com");

        // Sort by descending price
        page.waitForResponse("**/products?sort**",
                () -> {
                    page.getByTestId("sort").selectOption("Price (High - Low)");
                });

        // Find all the prices on the page
        List<Double> productPrices = page.getByTestId("product-price")
                .allInnerTexts()
                .stream()
                .map(price -> Double.parseDouble(price.replace("$", "")))
                .collect(Collectors.toList());

        // Are the prices in the correct order
        Assertions.assertThat(productPrices)
                .isNotEmpty()
                .isSortedAccordingTo(Comparator.reverseOrder());
    }
    @AfterAll
    static void closeBrowser() {
        browser.close();
        playwright.close();

    }


}



