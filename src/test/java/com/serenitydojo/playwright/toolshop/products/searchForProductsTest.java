package com.serenitydojo.playwright.toolshop.products;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Tracing;
import com.serenitydojo.playwright.toolshop.fixtures.PlaywrightCucumberFixtures;
import com.serenitydojo.playwright.toolshop.pageobjects.ProductList;
import org.junit.jupiter.api.*;
import org.assertj.core.api.Assertions;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;


class searchForProductsTes extends PlaywrightCucumberFixtures {
    BrowserContext context;


    @BeforeEach
    void openHomePage() {
        page.navigate("https://practicesoftwaretesting.com");
    }

    // newly added code
    @BeforeEach
    void setUpTrace() throws IOException {
        //Files.createDirectories(Paths.get("target/trace")); // Ensure folder exists
        browserContext.tracing().start(new Tracing.StartOptions()
                .setSnapshots(true)
                .setScreenshots(true)
                .setSources(true)
        );
    }

    @AfterEach
    void recordTrace(TestInfo testInfo) {
        String traceName = testInfo.getDisplayName()
                .replace(" ", "-")
                .toLowerCase();
        browserContext.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("target/trace/" + traceName + ".zip"))
        );
    }

    @DisplayName("When there are matching result-tape")
    @Test
    void whenSearchingByKeyword_tape() {
        ProductList productlist = new ProductList(page);
        ProductList.searchByName_tape("tape");
       List<String> matchingProducts = productlist.getProductNames();

        Assertions.assertThat(matchingProducts).contains("Tape Measure 7.5m", "Measuring Tape", "Tape Measure 5m");
//        for (String matchingProduct : matchingProducts)
//            System.out.println(matchingProduct);
    }

    @DisplayName("When there are matching result-pliers")
    @Test
    void whenSearchingByKeyword_pliers() {
        ProductList productlist = new ProductList(page);
        ProductList.searchByName_pliers("pliers");
        List<String> matchingProducts = productlist.getProductNames();

       Assertions.assertThat(matchingProducts).contains("Combination Pliers", "Pliers", "Long Nose Pliers","Slip Joint Pliers");
//        for (String matchingProduct : matchingProducts)
//            System.out.println(matchingProduct);
    }

}


