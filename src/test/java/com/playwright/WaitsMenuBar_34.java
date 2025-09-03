package com.playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.junit.jupiter.api.*;

import javax.rmi.ssl.SslRMIClientSocketFactory;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class WaitsMenuBar_34 {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext browserContext;
    Page page;


    @BeforeAll
    static void initiateBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        browserContext = browser.newContext();
    }

    @BeforeEach
    void openBrowser() {
        page = browserContext.newPage();
        page.navigate("https://practicesoftwaretesting.com/");
    }

    @DisplayName("Click Menu bar - Wait for selector")
    @Test
    void shouldfilterproductsByCategoty_1() {
        page.getByRole(AriaRole.MENUBAR).getByText("Categories").click();
        page.getByRole(AriaRole.MENUBAR).getByText("Hand Tools").click();
        page.waitForSelector(".card",
               new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(2000));

        List<String> filteredProducts = page.locator("[data-test='product-name']").allInnerTexts();
//        assertThat(filteredProducts).contains("Sheet Sander", "Belt Sander", "Random Orbit Sander");
        assertThat(filteredProducts).contains("Updated Test Product", "Pliers", "Bolt Cutters");
        System.out.println("--------------Category: Power Tools--------------");
        for (String filteredProduct :filteredProducts )
            System.out.println(filteredProduct);
    }
//    void shouldfilterproductsByCategoty_2() {
//        page.getByRole(AriaRole.MENUBAR).getByText("Categories").click();
//        page.getByRole(AriaRole.MENUBAR).getByText("Hand Tools").click();
//        page.waitForSelector(".card",
//                new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(2000));
//
//        List<String> filteredProducts = page.locator("[data-test='product-name']").allInnerTexts();
//        assertThat(filteredProducts).contains("Updated Test Product", "Pliers");
//
//        System.out.println("--------------Category: Hand Tools--------------");
//        for (String filteredProduct :filteredProducts )
//            System.out.println(filteredProduct);
//    }
    @AfterAll
    public static void closeBrowser() {
        browser.close();
        playwright.close();

    }
}
