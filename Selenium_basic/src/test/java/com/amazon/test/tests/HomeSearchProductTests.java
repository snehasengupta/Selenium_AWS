package com.amazon.test.tests;

import com.amazon.test.pages.HomePage;
import com.amazon.test.pages.SearchResultsPage;
import com.amazon.test.pages.ProductDetailPage;
import com.amazon.test.utils.TestDataReader;
import com.amazon.test.utils.DriverFactory;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class HomeSearchProductTests extends BaseTest {

    @Test(description = "Verify that the Amazon Home Page loads successfully with the correct title")
    public void testHomePageLoadsSuccessfully() {
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        getTest().log(Status.INFO, "Wrapping driver in HomePage object");

        getTest().log(Status.INFO, "Getting page title");
        String title = homePage.getPageTitle();

        getTest().log(Status.INFO, "Asserting page title contains 'Amazon'");
        Assert.assertTrue(title.toLowerCase().contains("amazon"), 
            "Expected page title to contain 'Amazon' case-insensitively, but got: " + title);
    }

    @Test(description = "Verify searching a product keyword displays results")
    public void testSearchDisplaysResults() {
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        getTest().log(Status.INFO, "Navigated to home page");

        String keyword = TestDataReader.getSearchKeyword();
        getTest().log(Status.INFO, "Searching for product keyword: " + keyword);
        SearchResultsPage resultsPage = homePage.searchForProduct(keyword);

        getTest().log(Status.INFO, "Checking result count");
        int count = resultsPage.getResultCount();
        Assert.assertTrue(count > 0, "Expected at least 1 search result but got: " + count);
    }

    @Test(description = "Verify that search result titles contain the searched keyword")
    public void testSearchResultsContainKeyword() {
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        getTest().log(Status.INFO, "Navigated to home page");

        String keyword = TestDataReader.getSearchKeyword();
        getTest().log(Status.INFO, "Searching for product keyword: " + keyword);
        SearchResultsPage resultsPage = homePage.searchForProduct(keyword);

        getTest().log(Status.INFO, "Fetching all organic result titles");
        List<String> titles = resultsPage.getOrganicResultTitles();

        getTest().log(Status.INFO, "Checking titles contain searched keyword");
        Assert.assertFalse(titles.isEmpty(), "Expected result titles list to not be empty");
        for (int i = 0; i < titles.size(); i++) {
            String title = titles.get(i);
            Assert.assertTrue(title.toLowerCase().contains(keyword.toLowerCase()),
                "Expected result title at index " + i + " to contain keyword '" + keyword + "' but got: " + title);
        }
    }

    @Test(description = "Verify that results can be sorted by Price: Low to High")
    public void testSortByPriceLowToHigh() {
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        getTest().log(Status.INFO, "Navigated to home page");

        String keyword = TestDataReader.getSearchKeyword();
        getTest().log(Status.INFO, "Searching for product keyword: " + keyword);
        SearchResultsPage resultsPage = homePage.searchForProduct(keyword);

        getTest().log(Status.INFO, "Sorting results by Price: Low to High");
        resultsPage.sortByPriceLowToHigh();

        getTest().log(Status.INFO, "Getting organic displayed prices");
        List<Double> prices = resultsPage.getOrganicDisplayedPrices();

        getTest().log(Status.INFO, "Asserting prices are in non-decreasing order");
        Assert.assertFalse(prices.isEmpty(), "Expected prices list to not be empty after sorting");
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i + 1),
                "Expected price at index " + i + " (" + prices.get(i) + ") to be less than or equal to price at index " 
                + (i + 1) + " (" + prices.get(i + 1) + ")");
        }
    }

    @Test(description = "Verify that clicking a search result opens the Product Detail Page and displays the title")
    public void testProductDetailPageShowsTitle() {
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        getTest().log(Status.INFO, "Navigated to home page");

        String keyword = TestDataReader.getSearchKeyword();
        getTest().log(Status.INFO, "Searching for product keyword: " + keyword);
        SearchResultsPage resultsPage = homePage.searchForProduct(keyword);

        getTest().log(Status.INFO, "Clicking the first search result");
        ProductDetailPage detailPage = resultsPage.clickFirstResult();

        getTest().log(Status.INFO, "Fetching product title from detail page");
        String title = detailPage.getProductTitle();

        getTest().log(Status.INFO, "Asserting product title is not null or empty");
        Assert.assertTrue(title != null && !title.isEmpty(), "Expected product detail page title to not be null or empty");
    }

    @Test(description = "Verify that product availability text is shown on the detail page")
    public void testProductAvailabilityIsShown() {
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        getTest().log(Status.INFO, "Navigated to home page");

        String keyword = TestDataReader.getSearchKeyword();
        getTest().log(Status.INFO, "Searching for product keyword: " + keyword);
        SearchResultsPage resultsPage = homePage.searchForProduct(keyword);

        getTest().log(Status.INFO, "Clicking the first search result");
        ProductDetailPage detailPage = resultsPage.clickFirstResult();

        getTest().log(Status.INFO, "Getting availability text");
        String availability = detailPage.getAvailabilityText();

        getTest().log(Status.INFO, "Asserting availability text contains 'stock' case-insensitively");
        Assert.assertTrue(availability.toLowerCase().contains("stock"),
            "Expected availability text to contain 'stock' case-insensitively, but got: " + availability);
    }

    @Test(description = "Verify that adding a product to cart updates the cart badge count")
    public void testAddToCartUpdatesCartCount() {
        String stableUrl = TestDataReader.getStableProductUrl();
        getTest().log(Status.INFO, "Navigating directly to stable product detail page: " + stableUrl);
        DriverFactory.getDriver().get(stableUrl);
        ProductDetailPage detailPage = new ProductDetailPage(DriverFactory.getDriver());

        getTest().log(Status.INFO, "Clicking Add to Cart button");
        detailPage.addToCart();

        getTest().log(Status.INFO, "Wrapping driver in a new HomePage object");
        HomePage homeAgain = new HomePage(DriverFactory.getDriver());

        getTest().log(Status.INFO, "Asserting cart count badge equals '1'");
        String cartCount = homeAgain.getCartItemCount();
        Assert.assertEquals(cartCount, "1", "Expected cart count to be '1' after adding an item, but got: " + cartCount);
    }

    // Intentionally failing test per assignment requirement — demonstrates ExtentReports failure logging and screenshot capture.
    @Test(description = "Deliberately failing test case for verifying title mismatch logging")
    public void testIntentionalFailure_HomePageTitleMismatch() {
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        getTest().log(Status.INFO, "Navigated to home page");

        getTest().log(Status.INFO, "Asserting page title matches a non-existent wrong literal");
        Assert.assertEquals(homePage.getPageTitle(), "This Title Does Not Exist",
            "Deliberate title mismatch assertion failure to demo report logging and screenshot attachment.");
    }
}
