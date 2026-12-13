package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {
    private static final By HEADING = By.cssSelector(".features_items h2.title");

    @Test
    public void search() {
        BasePage page = new BasePage(driver());
        page.open("/products");
        page.type(By.id("search_product"), "top");
        page.click(By.id("submit_search"));
        Assert.assertTrue(page.text(HEADING).equalsIgnoreCase("Searched Products"));
        Assert.assertFalse(driver().findElements(By.cssSelector(".productinfo")).isEmpty());
    }

    @Test
    public void categoryAndBrandFilter() {
        BasePage page = new BasePage(driver());
        page.open("/category_products/1");
        Assert.assertTrue(page.text(HEADING).toLowerCase().contains("women"));
        page.open("/brand_products/Polo");
        Assert.assertTrue(page.text(HEADING).toLowerCase().contains("polo"));
    }

    @Test
    public void submitReview() {
        BasePage page = new BasePage(driver());
        page.open("/product_details/1");
        page.type(By.id("name"), "QA User");
        page.type(By.id("email"), "qa@example.com");
        page.type(By.id("review"), "Automated test review");
        page.click(By.id("button-review"));
        Assert.assertTrue(page.text(By.cssSelector("#review-section .alert-success")).contains("Thank you"));
    }
}
