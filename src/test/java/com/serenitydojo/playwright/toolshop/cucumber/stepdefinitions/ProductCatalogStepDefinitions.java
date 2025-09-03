package com.serenitydojo.playwright.toolshop.cucumber.stepdefinitions;

import com.serenitydojo.playwright.toolshop.fixtures.ProductSummary;
import com.serenitydojo.playwright.toolshop.pageobjects.NavBar;
import com.serenitydojo.playwright.toolshop.pageobjects.ProductList;
import com.serenitydojo.playwright.toolshop.pageobjects.SearchComponent;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.toList;
import static org.assertj.core.api.AssertionsForClassTypes.tuple;

public class ProductCatalogStepDefinitions {

    NavBar navBar;
    SearchComponent searchComponent;
    ProductList productList;


    @Before
    public void setupPageObjects() {
        navBar = new NavBar(PlaywrightCucumberFixtures.getPage());
        searchComponent = new SearchComponent(PlaywrightCucumberFixtures.getPage());
        productList = new ProductList(PlaywrightCucumberFixtures.getPage());
    }

    @Given("Sally is on the home page")
    public void sally_is_on_the_home_page() {
        navBar.openHomePage();

    }

    @When("she searches for {string}")
    public void she_searches_for(String searchTerm) {
        SearchComponent.searchBy(searchTerm);

    }

    @Then("the {string} product should be displayed")
    public void the_product_should_be_displayed(String productName) {
        List<String> matchingProducts = productList.getProductNames();
        System.out.println(matchingProducts);
        Assertions.assertThat(matchingProducts).contains(productName);


    }

    @DataTableType
    public ProductSummary productSummaryRow(Map<String, String> productData) {
        return new ProductSummary(productData.get("Product"), productData.get("Price"));
    }

    @Then("the following products should be displayed:")
    public void theFollowingProductsShouldBeDisplayed(List<ProductSummary> expectedProductsSummary) {
        List<ProductSummary> matchingProducts = productList.getProductSummary();
        Assertions.assertThat(matchingProducts)
                .extracting(ProductSummary::getName, ProductSummary::getPrice)
                .containsExactlyInAnyOrderElementsOf(
                        expectedProductsSummary.stream()
                                .map(p -> tuple(p.getName(), p.getPrice()))
                                .collect(toList())
                );
    }

    @Then("no products found should be displayed")
    public void noProductsFoundShouldBeDisplayed() {
        List<ProductSummary> matchingProducts = productList.getProductSummary();
        Assertions.assertThat(matchingProducts).isEmpty();
    }

    @And("the message {string} is displayed")
    public void theMessageIsDisplayed(String message) {
        String completionMessage = productList.getSearchCompletionMessage();
        Assertions.assertThat(completionMessage).isEqualTo(message);
    }

    @And("she filters by {string}")
    public void sheFiltersBy(String filterName) {
        searchComponent.filterBy(filterName);

    }

    @When("she sorts by {string}")
    public void sheSortsBy(String softFilter) {
        searchComponent.sortBy(softFilter);
    }

    @Then("the first product displayed should be {string}")
    public void theFirstProductDisplayedShouldBe(String firstProductName) {
        List<String> matchingProducts = productList.getProductNames();
        Assertions.assertThat(matchingProducts).startsWith(firstProductName);

    }
}
