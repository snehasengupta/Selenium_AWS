package com.amazon.test.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailPage extends BasePage {

    @FindBy(id = "productTitle")
    private WebElement productTitleElement;

    @FindBy(id = "add-to-cart-button")
    private WebElement addToCartButton;

    @FindBy(id = "availability")
    private WebElement availabilityElement;

    @FindBy(css = "span.a-price span.a-offscreen")
    private WebElement priceElement;

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public String getProductTitle() {
        return getText(productTitleElement).trim();
    }

    public String getAvailabilityText() {
        return getText(availabilityElement);
    }

    public double getPrice() {
        String priceText = getText(priceElement).trim();
        if (priceText.isEmpty()) {
            priceText = priceElement.getAttribute("textContent").trim();
        }
        priceText = priceText.replace("₹", "").replace(",", "").trim();
        return Double.parseDouble(priceText);
    }

    public void addToCart() {
        click(addToCartButton);
    }
}
