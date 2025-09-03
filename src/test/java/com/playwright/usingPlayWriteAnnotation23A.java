package com.playwright;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@UsePlaywright(UsingPlayWriteAnnotation_23.class)
public class usingPlayWriteAnnotation23A {
    @DisplayName("Search Pliers on the page")
    @Test
    public void searchPliers(Page page) {
        page.navigate("https://practicesoftwaretesting.com/");
        page.waitForLoadState(LoadState.NETWORKIDLE);
        //page.locator("[placeholder='Search']").fill("Pliers");
        page.getByPlaceholder(("Search")).fill("Pliers");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
        page.waitForLoadState(LoadState.NETWORKIDLE);
        assertThat(page.locator(".card")).hasCount(4);
        List<String> productNames = page.getByTestId("product-name").allTextContents();
        System.out.println("----------------List of Products----------------");
        for (String productname : productNames)
            System.out.println(productname);


        System.out.println("----------------List of Products 'Out of Stock'----------------");
        //Locator outOfStockItem = page.locator(".card").filter(new Locator.FilterOptions().setHasText("out-of-stock")).getByTestId("product-name");
        List<String> outOfStockItems = page.locator(".card").filter(new Locator.FilterOptions().setHasText("Out of stock")).allTextContents();
        System.out.println("No.of Products with Out of stock:  " + outOfStockItems.size());
        for (String stockinette : outOfStockItems)
            System.out.println(stockinette);

    }


}
