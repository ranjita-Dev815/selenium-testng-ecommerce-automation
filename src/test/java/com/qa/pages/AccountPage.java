package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage {
    public static final String PASSWORD = "Test@12345";

    public AccountPage(WebDriver driver) { super(driver); }

    /** Creates a new account and returns its unique email. */
    public String register() {
        String email = "qa" + System.currentTimeMillis() + "@example.com";
        open("/login");
        type(qa("signup-name"), "QA User");
        type(qa("signup-email"), email);
        click(qa("signup-button"));
        type(qa("password"), PASSWORD);
        type(qa("first_name"), "QA");
        type(qa("last_name"), "User");
        type(qa("address"), "1 Test Street");
        select(qa("country"), "India");
        type(qa("state"), "Telangana");
        type(qa("city"), "Test City");
        type(qa("zipcode"), "500001");
        type(qa("mobile_number"), "9000000000");
        click(qa("create-account"));
        text(qa("account-created"));
        click(qa("continue-button"));
        return email;
    }

    public void login(String email, String password) {
        open("/login");
        type(qa("login-email"), email);
        type(qa("login-password"), password);
        click(qa("login-button"));
    }

    public void logout() { click(By.cssSelector("a[href='/logout']")); }

    public String deleteAccount() {
        click(By.cssSelector("a[href='/delete_account']"));
        return text(qa("account-deleted"));
    }
}
