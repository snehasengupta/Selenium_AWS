package com.amazon.test.tests;

import com.amazon.test.pages.HomePage;
import com.amazon.test.pages.LoginPage;
import com.amazon.test.pages.SearchResultsPage;
import com.amazon.test.pages.ProductDetailPage;
import com.amazon.test.pages.CartPage;
import com.amazon.test.utils.TestDataReader;
import com.amazon.test.utils.DriverFactory;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartLoginTests extends BaseTest {

    @Test(description = "Verify that clicking Sign In on HomePage navigates to the LoginPage")
    public void testClickSignInNavigatesToLoginPage() {
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        getTest().log(Status.INFO, "Wrapping driver in HomePage object");

        getTest().log(Status.INFO, "Clicking on Sign In link");
        LoginPage loginPage = homePage.clickSignIn();

        getTest().log(Status.INFO, "Asserting userId input is displayed on LoginPage");
        Assert.assertTrue(loginPage.isUserIdInputDisplayed(), 
            "Expected email/phone input field to be displayed on the login page.");
    }

    @Test(description = "Verify that entering a valid user ID and continuing shows the password input field")
    public void testEnterUserIdAndContinueShowsPasswordField() {
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        getTest().log(Status.INFO, "Navigated to home page");

        getTest().log(Status.INFO, "Clicking on Sign In");
        LoginPage loginPage = homePage.clickSignIn();

        String email = TestDataReader.getLoginTestEmail();
        getTest().log(Status.INFO, "Entering test user email: " + email);
        loginPage.enterUserId(email);

        getTest().log(Status.INFO, "Clicking continue");
        loginPage.clickContinue();

        getTest().log(Status.INFO, "Asserting password input field is displayed");
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), 
            "Expected password input field to be visible after continuing with a valid user ID.");
    }

    @Test(description = "Verify that entering an invalid/malformed user ID shows a validation error alert")
    public void testInvalidUserIdShowsValidationError() {
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        getTest().log(Status.INFO, "Navigated to home page");

        getTest().log(Status.INFO, "Clicking on Sign In");
        LoginPage loginPage = homePage.clickSignIn();

        String invalidEmail = TestDataReader.getInvalidUserId();
        getTest().log(Status.INFO, "Entering invalid user ID: " + invalidEmail);
        loginPage.enterUserId(invalidEmail);

        getTest().log(Status.INFO, "Clicking continue");
        loginPage.clickContinue();

        getTest().log(Status.INFO, "Asserting invalid email alert error is displayed");
        Assert.assertTrue(loginPage.isInvalidEmailErrorDisplayed(), 
            "Expected the malformed user ID validation error alert to be visible.");
    }

    // Intentionally failing test per assignment requirement — demonstrates ExtentReports failure logging and screenshot capture.
    @Test(description = "Deliberately failing test case for verifying wrong cart subtotal assertion logging")
    public void testIntentionalFailure_WrongCartSubtotal() {
        String stableUrl = TestDataReader.getStableProductUrl();
        getTest().log(Status.INFO, "Navigating directly to stable product detail page: " + stableUrl);
        DriverFactory.getDriver().get(stableUrl);
        ProductDetailPage detailPage = new ProductDetailPage(DriverFactory.getDriver());

        getTest().log(Status.INFO, "Adding product to cart");
        detailPage.addToCart();

        getTest().log(Status.INFO, "Navigating to Cart Page");
        CartPage cartPage = new HomePage(DriverFactory.getDriver()).goToCart();

        getTest().log(Status.INFO, "Asserting that cart subtotal is an obviously wrong value");
        String subtotal = cartPage.getSubtotalText();
        Assert.assertEquals(subtotal, "₹0.00", 
            "Deliberate subtotal mismatch assertion failure to demo report logging and screenshot attachment.");
    }
}
