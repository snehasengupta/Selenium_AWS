package com.amazon.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class SearchResultsPage extends BasePage {

    @FindBy(css = "div[data-component-type='s-search-result']")
    private List<WebElement> searchResultItems;

    @FindBy(id = "s-result-sort-select")
    private WebElement sortDropdown;

    @FindBy(xpath = "//span[contains(text(),'results for')]")
    private WebElement resultsCountText;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public void waitForResultsToLoad() {
        waitForVisibility(resultsCountText);
    }

    public List<String> getAllResultTitles() {
        List<String> titles = new ArrayList<>();
        for (WebElement item : searchResultItems) {
            try {
                WebElement h2 = item.findElement(By.cssSelector("h2"));
                String title = h2.getText().trim();
                titles.add(title);
            } catch (Exception e) {
                // Skip stale or missing elements
            }
        }
        return titles;
    }

    public List<String> getOrganicResultTitles() {
        List<String> titles = new ArrayList<>();
        for (WebElement item : searchResultItems) {
            try {
                WebElement h2 = item.findElement(By.cssSelector("h2"));
                String ariaLabel = h2.getAttribute("aria-label");
                if (ariaLabel == null || !ariaLabel.toLowerCase().contains("sponsored")) {
                    String title = h2.getText().trim();
                    titles.add(title);
                }
            } catch (Exception e) {
                // Skip stale or missing elements
            }
        }
        return titles;
    }

    public int getResultCount() {
        return searchResultItems.size();
    }

    public String getResultsCountText() {
        return getText(resultsCountText);
    }

    public void sortByPriceLowToHigh() {
        waitForClickable(sortDropdown);
        Select select = new Select(sortDropdown);
        select.selectByVisibleText("Price: Low to High");
    }

    public List<Double> getAllDisplayedPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement item : searchResultItems) {
            try {
                WebElement priceElement = item.findElement(By.cssSelector("span.a-price > span.a-offscreen"));
                String priceText = priceElement.getText().trim();
                if (priceText.isEmpty()) {
                    priceText = priceElement.getAttribute("textContent").trim();
                }
                // Strip currency symbol and commas
                priceText = priceText.replace("₹", "").replace(",", "").trim();
                double price = Double.parseDouble(priceText);
                prices.add(price);
            } catch (Exception e) {
                // Skip items without prices or parsing errors
            }
        }
        return prices;
    }

    public List<Double> getOrganicDisplayedPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement item : searchResultItems) {
            try {
                WebElement h2 = item.findElement(By.cssSelector("h2"));
                String ariaLabel = h2.getAttribute("aria-label");
                if (ariaLabel == null || !ariaLabel.toLowerCase().contains("sponsored")) {
                    WebElement priceElement = item.findElement(By.cssSelector("span.a-price > span.a-offscreen"));
                    String priceText = priceElement.getText().trim();
                    if (priceText.isEmpty()) {
                        priceText = priceElement.getAttribute("textContent").trim();
                    }
                    // Strip currency symbol and commas
                    priceText = priceText.replace("₹", "").replace(",", "").trim();
                    double price = Double.parseDouble(priceText);
                    prices.add(price);
                }
            } catch (Exception e) {
                // Skip items without prices or parsing errors
            }
        }
        return prices;
    }

    public ProductDetailPage clickFirstResult() {
        if (searchResultItems.isEmpty()) {
            throw new RuntimeException("No search results found to click.");
        }
        java.util.Set<String> existingHandles = driver.getWindowHandles();
        for (WebElement item : searchResultItems) {
            try {
                WebElement h2 = item.findElement(By.cssSelector("h2"));
                String ariaLabel = h2.getAttribute("aria-label");
                if (ariaLabel == null || !ariaLabel.toLowerCase().contains("sponsored")) {
                    WebElement anchor = item.findElement(By.xpath(".//h2/.."));
                    anchor.click();
                    switchToNewWindow(existingHandles);
                    return new ProductDetailPage(driver);
                }
            } catch (Exception e) {
                // Skip and check next item
            }
        }
        throw new RuntimeException("No non-sponsored/organic search results found to click.");
    }
}
