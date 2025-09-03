package com.serenitydojo.playwright.toolshop.fixtures;

public class ProductSummary {
    public String name;
    public String price;

    public ProductSummary(String name, String price) {

        this.name = name;
        this.price = price;
    }
    public String getName() { return name; }
    public String getPrice() { return price; }

    @Override
    public String toString() {
        return "ProductSummary { " +
                "name='" + name + '\'' +
                ", price='" + price + '\'' +
                " }";
    }
}
