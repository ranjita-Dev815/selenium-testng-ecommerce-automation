package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.AccountPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountTest extends BaseTest {
    @Test
    public void registerLogoutLoginDelete() {
        AccountPage account = new AccountPage(driver());
        String email = account.register();
        account.logout();
        account.login(email, AccountPage.PASSWORD);
        Assert.assertTrue(account.text(By.cssSelector(".navbar-nav")).contains("Logged in as"));
        Assert.assertTrue(account.deleteAccount().equalsIgnoreCase("Account Deleted!"));
    }

    @Test
    public void invalidLogin() {
        AccountPage account = new AccountPage(driver());
        account.login("nobody@example.com", "wrong");
        Assert.assertTrue(account.text(By.cssSelector(".login-form p")).contains("incorrect"));
    }
}
