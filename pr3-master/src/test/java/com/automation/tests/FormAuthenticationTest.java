package com.automation.tests;

import com.automation.pages.LoginPage;
import com.automation.pages.SecureAreaPage;
import com.automation.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormAuthenticationTest extends BaseTest {

    @Test
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.openLoginPage();
        loginPage.login("standard_user", "secret_sauce");

        SecureAreaPage secureAreaPage = new SecureAreaPage(driver, wait);
        boolean isLogoutButtonDisplayed = secureAreaPage.isLogoutButtonDisplayed();

        Assert.assertTrue(isLogoutButtonDisplayed, "User should be redirected to inventory page after successful login");
    }

    @Test
    public void testFailedLogin() {
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.openLoginPage();
        loginPage.login("standard_user", "wrong_password");

        String flashMessage = loginPage.getFlashMessage();
        Assert.assertTrue(flashMessage.contains("Epic sadface: Username and password do not match any user in this service"), 
                "Expected error message not found. Actual message: " + flashMessage);
    }
}
