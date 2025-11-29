package org.example.theinternet.pages;

import org.example.theinternet.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SecureAreaPage extends BasePage {

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "div.flash.success")
    private WebElement successFlashMessage;

    @FindBy(css = "a.button.secondary.radius")
    private WebElement logoutButton;

    public String getSuccessMessage() {
        return getText(successFlashMessage);
    }

    public boolean isLogoutButtonDisplayed() {
        return logoutButton.isDisplayed();
    }
}
