package com.playwright;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.List;

public class searchComponent {
    private final Page page;

    public searchComponent(Page page) {
        this.page = page;

    }

    public void searchBy(String keyWord) {
        page.waitForResponse("**/products/search?q=tape", () -> {
            page.getByPlaceholder("Search").fill("tape");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
        });
    }

    public List<String> getProductNames() {
        return page.locator("[data-test='product-name']")
                .allInnerTexts();

    }
}
