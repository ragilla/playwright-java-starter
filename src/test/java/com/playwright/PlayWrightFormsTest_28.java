package com.playwright;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.LoadState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@UsePlaywright(UsingPlayWriteAnnotation_23.class)
public class PlayWrightFormsTest_28 {
    @BeforeEach
    void openContactPage(Page page) {
        page.navigate("https://practicesoftwaretesting.com/contact");
    }

    @DisplayName("Interacting with forms")
    @Test
    void completeForm(Page page) throws URISyntaxException {
        Locator firstNameField = page.getByLabel("First name");
        Locator lastNameField = page.getByLabel("Last name");
        Locator emailNameField = page.getByLabel("Email");
        Locator subjectField = page.getByLabel("Subject");
        Locator messageField = page.getByLabel("Message");
        //Locator uploadField = page.getByLabel("Attachment");

        Locator sendButton = page.getByText("Send");

        firstNameField.fill("Munindhar");
        lastNameField.fill("Ragilla");
        emailNameField.fill("ragilla.munindhar@cleanharbors.com");
        subjectField.selectOption("Warranty");
        messageField.fill("Clean Harbors, Inc. is a leading provider of environmental and industrial services in North America.");

        // File upload - Copy - Path from source route
        Path filetoUpload = Paths.get(ClassLoader.getSystemResource("sample.txt").toURI());
        page.setInputFiles("#attachment", filetoUpload);

        sendButton.click();
        page.waitForLoadState(LoadState.NETWORKIDLE);

        List<String> alertMessages = page.locator(".alert").allTextContents();
        for (String alertMsg : alertMessages)
            System.out.println(alertMsg);
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/test/resources/screenshot-c.png")).setFullPage(true));
    }
}
