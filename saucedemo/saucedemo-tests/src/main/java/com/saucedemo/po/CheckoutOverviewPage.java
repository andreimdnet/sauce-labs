package com.saucedemo.po;

import com.saucedemo.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckoutOverviewPage {
    public final HeaderSection headerSection = new HeaderSection();
    private final By allProducts = By.cssSelector("div[class='cart_item']");
    private final By productName = By.cssSelector("div[class='inventory_item_name']");
    private final By cancel = By.cssSelector("#cancel");
    private final By finish = By.cssSelector("#finish");
    private final By paymentInfoValue = By.cssSelector("div[data-test='payment-info-value']");
    private final By shippingInfoValue = By.cssSelector("div[data-test='shipping-info-value']");
    private final By subtotal = By.cssSelector("div[data-test='subtotal-label']");
    private final By tax = By.cssSelector("div[data-test='tax-label']");
    private final By total = By.cssSelector("div[data-test='total-label']");

    private List<WebElement> getCartProducts() {
        return WaitUtil.waitForElementsVisibility(allProducts);
    }

    private WebElement getProductWithName(String productName) {
        return getCartProducts().stream()
                .filter(p -> p.findElement(this.productName).getText().equals(productName))
                .findFirst()
                .orElse(null);
    }

    public boolean containsProduct(String productName) {
        return getProductWithName(productName) != null;
    }

    public boolean isPaymentInfoVisible() {
        try {
            WaitUtil.waitForElementVisibility(paymentInfoValue);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getPaymentInfoText() {
        return WaitUtil.waitForElementVisibility(paymentInfoValue).getText();
    }

    public boolean isShippingInfoVisible() {
        try {
            WaitUtil.waitForElementVisibility(shippingInfoValue);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getShippingInfoText() {
        return WaitUtil.waitForElementVisibility(shippingInfoValue).getText();
    }

    public String getSubtotalText() {
        return WaitUtil.waitForElementVisibility(subtotal).getText();
    }

    public String getTaxText() {
        return WaitUtil.waitForElementVisibility(tax).getText();
    }

    public String getTotalText() {
        return WaitUtil.waitForElementVisibility(total).getText();
    }

    public CheckoutCompletePage finish() {
        WaitUtil.scrollThenClick(finish);
        return new CheckoutCompletePage();
    }

    public ProductsPage cancel() {
        WaitUtil.scrollThenClick(cancel);
        return new ProductsPage();
    }
}
