package com.serenitydojo.playwright.toolshop.pageobjects;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class SearchComponent {
    private static Page page;

    public SearchComponent(Page page) {
        this.page = page;
    }

    public static void searchBy(String keyword) {
        page.waitForResponse("**/products/search?**", () -> {
            page.getByPlaceholder("Search").fill(keyword);
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
        });
    }

    public void clearSearch() {
        page.waitForResponse("**/products**", () -> {
            page.getByTestId("search-reset").click();
        });
    }

    public void filterBy(String filterName) {
        page.waitForResponse("**/products?**by_category=**", () -> {
            page.getByLabel(filterName).click();
        });
    }

    //    public void sortBy(String sortFilter) {
//        page.waitForResponse("**/products?sort=**", () -> {
//            page.getByTestId("sort").selectOption(sortFilter);
//        });
//        page.waitForTimeout(250);
//    }

    // above code replaced with the below to make it more robust by waiting for the network response
    public void sortBy(String sortFilter) {
        page.waitForResponse(
                response -> response.url().matches(".*/products\\?page=0&sort=(name|price),(asc|desc)&between=price,1,100.*")
                        && response.status() == 200,
                () -> page.getByTestId("sort").selectOption(sortFilter)
    );
        page.waitForTimeout(250);
    }

//https://api.practicesoftwaretesting.com/products?page=0&sort=name,asc&between=price,1,100
//https://api.practicesoftwaretesting.com/products?page=0&sort=name,desc&between=price,1,100
//https://api.practicesoftwaretesting.com/products?page=0&sort=price,desc&between=price,1,100
//https://api.practicesoftwaretesting.com/products?page=0&sort=price,asc&between=price,1,100
}
