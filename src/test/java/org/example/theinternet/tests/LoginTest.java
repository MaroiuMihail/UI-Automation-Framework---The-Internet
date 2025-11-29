package org.example.theinternet.tests;

import org.example.theinternet.base.BaseTest;
import org.example.theinternet.pages.LoginPage;
import org.example.theinternet.pages.SecureAreaPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin_shouldSucceed() {

        getDriver().get(BASE_URL + "/login");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("tomsmith", "SuperSecretPassword!");

        SecureAreaPage secureAreaPage = new SecureAreaPage(getDriver());

        Assert.assertTrue(
                secureAreaPage.isLogoutButtonDisplayed(),
                "Logout button should be visible after login."
        );

        Assert.assertTrue(
                secureAreaPage.getSuccessMessage().contains("You logged into a secure area!"),
                "Success message should confirm successful login."
        );
    }

    @Test
    public void invalidLogin_shouldShowError() {
        getDriver().get(BASE_URL + "/login");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("tomsmith", "WrongPassword");

        String flash = loginPage.getFlashMessageText();

        Assert.assertTrue(
                flash.contains("Your password is invalid!"),
                "Error message should mention invalid password. Actual: " + flash
        );
    }
}

