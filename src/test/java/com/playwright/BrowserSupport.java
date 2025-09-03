package com.playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

public class BrowserSupport {

    @Test
    void browserSupport(){
        try(Playwright playwright = Playwright.create()) {
            BrowserType type = playwright.chromium();
            try(Browser browser = type.launch()){
                Page page = browser.newPage();
                page.navigate("https://www.cleanharbors.com/");
                page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(type.name()+".jpeg")));

            }



        }
    }
}
