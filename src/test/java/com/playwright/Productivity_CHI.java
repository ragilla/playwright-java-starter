package com.playwright;


import com.microsoft.playwright.*;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@UsePlaywright(UsingPlayWriteAnnotation_23.class)
public class Productivity_CHI {
    @BeforeEach
    void openContactPage(Page page) {
        page.navigate("https://winwebtest.cleanharbors.com/");
    }

    @DisplayName("This code for click on the MMAINT screen continuosly")
    @Test
    void clickMultipleTimes(Page page) {
        String[] salesOrderEntries = {"2504338015", "2504338016", "2504338017"}; // Example entries
        while (true) {
            FrameLocator iframe1 = page.frameLocator("iframe[name='idFrameBanner']");
            Locator frameNameInput = iframe1.locator("[name='txtFrameName']");
            frameNameInput.waitFor();
            frameNameInput.fill("MMAINT");
            Locator clickIcon = iframe1.locator("[name='imgbtnNext']");
            clickIcon.click();
            FrameLocator iframe2 = page.frameLocator("iframe[name='idFrameCRM']");
            iframe2.locator("[name='txtSalesOrder']").waitFor();
            Locator salesOrderentry = iframe2.locator("[name='txtSalesOrder']");
            salesOrderentry.fill("2504338015");
            FrameLocator iframe3 = page.frameLocator("iframe[name='idFrameCRM']");
            Locator clickBynacular = iframe3.locator("[name='imgbtnManifestSearch']");
            clickBynacular.click();
            page.waitForTimeout(8000);

        }
    }
}
