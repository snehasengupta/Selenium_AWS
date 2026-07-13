package com.amazon.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    @FindBy(css = "#sc-active-cart div[data-asin]")
    private List<WebElement> cartItemRows;

    @FindBy(id = "sc-subtotal-amount-activecart")
    private WebElement subtotalAmount;

    @FindBy(id = "sc-subtotal-label-activecart")
    private WebElement subtotalLabel;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getCartItemCount() {
        return cartItemRows.size();
    }

    public String getSubtotalText() {
        return getText(subtotalAmount);
    }

    public String getSubtotalLabelText() {
        return getText(subtotalLabel);
    }

    public List<String> getAllItemTitles() {
        List<String> titles = new ArrayList<>();
        for (WebElement row : cartItemRows) {
            try {
                WebElement link = row.findElement(By.cssSelector(".sc-product-link"));
                String title = link.getText().trim();
                titles.add(title);
            } catch (Exception e) {
                // Skip missing/stale items
            }
        }
        return titles;
    }

    public void removeFirstItem() {
        if (!cartItemRows.isEmpty()) {
            WebElement firstRow = cartItemRows.get(0);
            WebElement deleteButton = firstRow.findElement(By.cssSelector("input[type='submit'][value='Delete']"));
            deleteButton.click();
        }
    }
}
