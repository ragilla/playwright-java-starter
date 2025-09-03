package com.playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import org.junit.jupiter.api.*;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import static org.assertj.core.api.Assertions.assertThat;

public class MakingAssertions_31 {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext browserContext;
    Page page;

    @BeforeAll
    static void initBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        browserContext = browser.newContext();
        playwright.selectors().setTestIdAttribute("data-test");
    }

    @BeforeEach
    public void invokeBrowser() {
        page = browserContext.newPage();
        page.navigate("https://practicesoftwaretesting.com/");
        page.waitForCondition(() -> page.getByTestId("product-name").count() > 0);
    }

    @DisplayName("Making assertions about data values")
    @Test
    void allProductPricesShouldBeCorrectedValues() {
        List<Double> prices = page.getByTestId("product-price")
                .allInnerTexts()
                .stream()
                .map(price -> Double.parseDouble(price.replace("$","")))
                .collect(Collectors.toList());

                assertThat(prices).isNotEmpty()
                                    .allMatch(price -> price > 0)
                                    .doesNotContain(0.0);
    }
    @DisplayName("Sorting in the Alphabetical order A - Z")
    @Test
    void shouldSortIntheAlphabeticalOrder(){
        page.getByLabel("sort").selectOption("Name (A - Z)");
        page.waitForLoadState(LoadState.NETWORKIDLE);

        List<String> productNames = page.getByTestId("product-name").allTextContents();
        assertThat(productNames).isSortedAccordingTo(String.CASE_INSENSITIVE_ORDER);
        System.out.println("Sorted Order A - Z");
        for(String productname : productNames)
            System.out.println(productname);
    }
    @DisplayName("Sorting in the Alphabetical order Z - A")
    @Test
    void shouldSortIntheReverserAlphabeticalOrder(){
        page.getByLabel("sort").selectOption("Name (Z - A)");
        page.waitForLoadState(LoadState.NETWORKIDLE);

        List<String> productNames = page.getByTestId("product-name").allTextContents();
        assertThat(productNames).isSortedAccordingTo(Comparator.reverseOrder());
        System.out.println("Sorted Order Z - A");
        for(String productname : productNames)
            System.out.println(productname);
    }



    @AfterAll
    public static void closeBrowser() {
        browser.close();
        playwright.close();
    }


}
