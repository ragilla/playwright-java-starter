package com.playwright;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

@UsePlaywright
public class SecondPwScript {
    @Test
    void shouldShowPageTitle(Page page) {
        page.navigate("https://practicesoftwaretesting.com/");
        String title = page.title();
        Assertions.assertTrue(title.contains("Practice Software Testing - Toolshop - v5.0"));
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("shouldShowPageTitle.png"))
                .setFullPage(true));
    }

    @Test
    void searchByKeyword(Page page) {
        page.navigate("https://practicesoftwaretesting.com/");
        page.locator("[placeholder=Search]").fill("Pliers");
        page.locator("button:has-text('Search')").click();
        int matchingCount = page.locator(".card").count();
        System.out.println(matchingCount);
        Assertions.assertTrue(matchingCount > 0);
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("searchByKeyword.png"))
                .setFullPage(true));
    }
}
