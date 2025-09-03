package com.serenitydojo.playwright.toolshop.pageobjects;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.serenitydojo.playwright.toolshop.fixtures.ProductSummary;

import java.util.List;
import java.util.stream.Collectors;


public class ProductList {
    protected static Page page;

    public ProductList(Page page) {

        ProductList.page = page;
    }

    public static void searchByName_tape(String product) {
        page.waitForResponse("**/products/search?q=tape", () -> {
            page.getByPlaceholder("Search").fill("tape");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
        });
    }

    public static void searchByName_pliers(String product) {
        page.waitForResponse("**/products/search?q=pliers", () -> {
            page.getByPlaceholder("Search").fill("pliers");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
        });
    }

    public List<String> getProductNames() {
        return page.locator("[data-test='product-name']")
                .allInnerTexts();

    }

    public List<ProductSummary> getProductSummary() {
        return page.locator(".card").all()
                .stream()
                .map(productCard -> {
                    String productName = productCard.getByTestId("product-name").textContent().trim();
                    String productPrice = productCard.getByTestId("product-price").textContent().trim();
                    return new ProductSummary(productName, productPrice);
                }).collect(Collectors.toList());
    }


    public String getSearchCompletionMessage() {
        return page.getByTestId("search_completed").textContent();
    }
}
