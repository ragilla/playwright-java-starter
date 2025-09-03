package com.playwright;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import org.assertj.core.api.Assertions;

public class ApiTest {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            APIRequestContext request = playwright.request().newContext();

            APIResponse response = request.get("https://jsonplaceholder.typicode.com/posts/1");
            System.out.println("Status: " + response.status());
            System.out.println("Response: " + response.text());

            // Assertions (example using AssertJ)
            Assertions.assertThat(response.status()).isEqualTo(200);
            Assertions.assertThat(response.text()).contains("userId");
        }
    }
}
