package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormsTest extends BaseTest {
    @Test
    public void contactUs() {
        BasePage page = new BasePage(driver());
        page.open("/contact_us");
        page.type(BasePage.qa("name"), "QA User");
        page.type(BasePage.qa("email"), "qa@example.com");
        page.type(BasePage.qa("subject"), "Test");
        page.type(BasePage.qa("message"), "Automated message");
        page.click(BasePage.qa("submit-button"));
        driver().switchTo().alert().accept();
        Assert.assertTrue(page.text(By.cssSelector(".status.alert-success")).contains("Success"));
    }

    @Test
    public void subscribe() {
        BasePage page = new BasePage(driver());
        page.type(By.id("susbscribe_email"), "qa@example.com"); // id is spelled this way on the site
        page.click(By.id("subscribe"));
        Assert.assertTrue(page.text(By.id("success-subscribe")).contains("successfully subscribed"));
    }
}
