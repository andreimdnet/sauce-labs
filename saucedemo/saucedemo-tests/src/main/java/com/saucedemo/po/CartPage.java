package com.saucedemo.po;

import com.saucedemo.utils.TestUtil;
import com.saucedemo.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage {
    public final HeaderSection header = new HeaderSection();
    private final By allProducts = By.cssSelector("div[class='cart_item']");
    private final By productName = By.cssSelector("div[class='inventory_item_name']");
    private final By removeFromCart = By.cssSelector("button[name*='remove']");
    private final By continueShopping = By.cssSelector("#continue-shopping");
    private final By checkout = By.cssSelector("#checkout");
    private final By price = By.cssSelector("div[class='inventory_item_price']");
    private final By cartList = By.cssSelector("div.cart_list");
    private final By cartItem = By.cssSelector("div.cart_item");

    private List<WebElement> getCartProducts() {
        return WaitUtil.waitForElementsVisibility(allProducts);
    }

    private WebElement getProductWithName(String productName) {
        return getCartProducts().stream()
                .filter(p -> p.findElement(this.productName).getText().equals(productName))
                .findFirst()
                .orElse(null);
    }

    public CartPage removeFromCart(String productName) {
        TestUtil.subtractPrice(getPriceFromCartProduct(productName));
        WebElement btnRemoveFromCart = getProductWithName(productName).findElement(removeFromCart);
        WaitUtil.scrollIntoView(btnRemoveFromCart);
        btnRemoveFromCart.click();
        return this;
    }

    private String getPriceFromCartProduct(String productName) {
        WebElement priceElement = getProductWithName(productName).findElement(price);
        return priceElement.getText();
    }

    public boolean containsProduct(String productName) {
        return getProductWithName(productName) != null;
    }

    public ProductsPage continueShopping() {
        WaitUtil.scrollThenClick(continueShopping);
        return new ProductsPage();
    }

    public CheckoutInformationPage checkout() {
        WaitUtil.scrollThenClick(checkout);
        return new CheckoutInformationPage();
    }

    public int getCountOfCartProducts() {
        return getCartProducts().size();
    }

    public boolean containsNoItemsInCart() {
        WebElement c = WaitUtil.waitForElementVisibility(cartList);
        return WaitUtil.getFluentWait().until(driver -> {
            List<WebElement> items = c.findElements(cartItem);
            return items.isEmpty();
        });
    }
}
