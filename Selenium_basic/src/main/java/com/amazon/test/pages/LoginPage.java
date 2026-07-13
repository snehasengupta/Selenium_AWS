package com.amazon.test.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "ap_email_login")
    private WebElement userIdInput;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "ap_password")
    private WebElement passwordInput;

    @FindBy(id = "invalid-email-alert")
    private WebElement invalidEmailAlert;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUserId(String userId) {
        type(userIdInput, userId);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public boolean isPasswordFieldDisplayed() {
        return isDisplayed(passwordInput);
    }

    public boolean isUserIdInputDisplayed() {
        return isDisplayed(userIdInput);
    }

    public boolean isInvalidEmailErrorDisplayed() {
        return isDisplayed(invalidEmailAlert);
    }
}
