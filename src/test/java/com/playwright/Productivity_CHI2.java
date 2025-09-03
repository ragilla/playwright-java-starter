package com.playwright;


import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@UsePlaywright(UsingPlayWriteAnnotation_23.class)
public class Productivity_CHI2 {
    @BeforeEach
    void openContactPage(Page page) {
        page.navigate("https://winwebtest.cleanharbors.com/");
    }

    @DisplayName("This code for click on the WSLOCTN screen for location access")
    @Test
    void clickLocationAccess(Page page) {

        FrameLocator iframe1 = page.frameLocator("iframe[name='idFrameBanner']");
        Locator frameNameInput = iframe1.locator("[name='txtFrameName']");
        frameNameInput.waitFor();
        frameNameInput.fill("WSLOCTN");
        Locator clickIcon = iframe1.locator("[name='imgbtnNext']");
        clickIcon.click();
        FrameLocator iframe2 = page.frameLocator("iframe[name='idFrameCRM']");
        iframe2.locator("[name='txtCompanyCode']").waitFor();

        Locator locationEntry = iframe2.locator("[name='txtCompanyCode']");
        locationEntry.fill("KP");
        locationEntry.press("Tab");

        page.waitForTimeout(8000);


    }
}
