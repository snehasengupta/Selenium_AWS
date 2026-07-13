package com.amazon.test.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    // Note: These IDs are commonly documented and stable, but should be spot-checked
    // against the live Amazon site using browser dev tools as markup can change over time.
    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchInputBox;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchSubmitButton;

    @FindBy(id = "nav-link-accountList")
    private WebElement signInLink;

    @FindBy(id = "nav-hamburger-menu")
    private WebElement hamburgerMenuButton;

    @FindBy(id = "nav-cart")
    private WebElement cartLink;

    @FindBy(id = "nav-cart-count")
    private WebElement cartItemCountBadge;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public SearchResultsPage searchForProduct(String keyword) {
        type(searchInputBox, keyword);
        click(searchSubmitButton);
        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        resultsPage.waitForResultsToLoad();
        return resultsPage;
    }

    public LoginPage clickSignIn() {
        click(signInLink);
        return new LoginPage(driver);
    }

    public boolean isSignInLinkDisplayed() {
        return isDisplayed(signInLink);
    }

    public String getCartItemCount() {
        return getText(cartItemCountBadge);
    }

    public String getPageTitle() {
        waitForVisibility(searchInputBox);
        return driver.getTitle();
    }

    public CartPage goToCart() {
        click(cartLink);
        return new CartPage(driver);
    }
}
