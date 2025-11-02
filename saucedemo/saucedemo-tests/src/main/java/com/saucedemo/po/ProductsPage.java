package com.saucedemo.po;

import com.saucedemo.utils.TestUtil;
import com.saucedemo.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage {
    public final HeaderSection header = new HeaderSection();
    private final By allProducts = By.cssSelector("div[class='inventory_item']");
    private final By productName = By.cssSelector("div[class*='item_name']");
    private final By addToCart = By.cssSelector("button[name*='add-to-cart']");
    private final By removeFromCart = By.cssSelector("button[name*='remove']");
    private final By price = By.cssSelector("div[class='inventory_item_price']");
    private final By pageTitle = By.cssSelector("span[class='title']");
    private final By buttonContainer = By.cssSelector("button");

    private List<WebElement> getProducts() {
        return WaitUtil.waitForElementsVisibility(allProducts);
    }

    private WebElement getProductWithName(String productName) {
        return getProducts().stream()
                .filter(p -> p.findElement(this.productName).getText().equals(productName))
                .findFirst()
                .orElse(null);
    }

    private WebElement getButtonContainer(String productName) {
        return getProductWithName(productName).findElement(buttonContainer);
    }

    public String getButtonStateForProduct(String productName) {
        return getButtonContainer(productName).getText();
    }

    private String getPriceFromProduct(String productName) {
        WebElement priceElement = getProductWithName(productName).findElement(price);
        return priceElement.getText();
    }

    public ProductsPage addToCart(String productName) {
        WebElement btnAddToCart = getProductWithName(productName).findElement(addToCart);
        btnAddToCart.click();
        TestUtil.addToTotal(getPriceFromProduct(productName));
        return this;
    }

    public ProductsPage removeFromCart(String productName) {
        WebElement btnRemoveFromCart = getProductWithName(productName).findElement(removeFromCart);
        btnRemoveFromCart.click();
        TestUtil.subtractPrice(getPriceFromProduct(productName));
        return this;
    }

    public int getCountOfProducts() {
        return getProducts().size();
    }

    public String getTitlePage() {
        return WaitUtil.waitForElementVisibility(pageTitle).getText();
    }
}
