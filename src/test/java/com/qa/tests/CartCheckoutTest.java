package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.AccountPage;
import com.qa.pages.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartCheckoutTest extends BaseTest {
    private void addProduct(BasePage page, String quantity) {
        page.open("/product_details/1");
        page.type(By.id("quantity"), quantity);
        page.click(By.cssSelector("button.cart"));
        page.click(By.cssSelector("#cartModal a[href='/view_cart']"));
    }

    @Test
    public void addCheckQuantityAndRemove() {
        BasePage page = new BasePage(driver());
        addProduct(page, "3");
        Assert.assertEquals(page.text(By.cssSelector(".cart_quantity button")), "3");
        page.click(By.className("cart_quantity_delete"));
        Assert.assertTrue(page.text(By.id("empty_cart")).contains("Cart is empty"));
    }

    @Test
    public void placeOrder() {
        AccountPage account = new AccountPage(driver());
        account.register();
        addProduct(account, "1");
        account.click(By.cssSelector("a.check_out"));
        account.click(By.cssSelector("a[href='/payment']"));
        // dummy data only
        account.type(BasePage.qa("name-on-card"), "QA User");
        account.type(BasePage.qa("card-number"), "4111111111111111");
        account.type(BasePage.qa("cvc"), "123");
        account.type(BasePage.qa("expiry-month"), "12");
        account.type(BasePage.qa("expiry-year"), "2030");
        account.click(BasePage.qa("pay-button"));
        Assert.assertTrue(account.text(BasePage.qa("order-placed")).equalsIgnoreCase("Order Placed!"));
        account.deleteAccount();
    }
}
