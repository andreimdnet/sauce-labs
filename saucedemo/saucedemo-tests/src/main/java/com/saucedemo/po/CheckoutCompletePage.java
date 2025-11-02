package com.saucedemo.po;

import com.saucedemo.utils.WaitUtil;
import org.openqa.selenium.By;

public class CheckoutCompletePage {
    public final HeaderSection headerSection = new HeaderSection();
    private final By backToProducts = By.cssSelector("#back-to-products");
    private final By lblThankYou = By.cssSelector("h2[class='complete-header']");
    private final By lblEndMessage = By.cssSelector("div[class='complete-text']");
    private final By iconSuccess = By.cssSelector("img[class*='pony']");

    public String getThankYouText() {
        return WaitUtil.waitForElementVisibility(lblThankYou).getText();
    }

    public String getEndMessageText() {
        return WaitUtil.waitForElementVisibility(lblEndMessage).getText();
    }

    public boolean isSuccessIconDisplayed() {
        return WaitUtil.waitForElementVisibility(iconSuccess).isDisplayed();
    }

    public ProductsPage backHome() {
        WaitUtil.waitForElementVisibility(backToProducts).click();
        return new ProductsPage();
    }
}
