package com.saucedemo.po;

import com.saucedemo.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HeaderSection {
    private SidebarSection sidebarSection = new SidebarSection();
    private final By btnBurger = By.cssSelector("#react-burger-menu-btn");
    private final By lblPage = By.cssSelector(".app_logo");
    private final By btnCart = By.cssSelector("#shopping_cart_container");
    private final By lblCounter = By.cssSelector("span[class*='badge']");

    private boolean isCounterVisible() {
        WebElement counter;
        try {
            counter = WaitUtil.waitForElementVisibility(lblCounter);
            if (counter != null) return true;
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    public int getCartCounter() {
        return isCounterVisible() ?
                Integer.parseInt(WaitUtil.waitForElementVisibility(btnCart).getText()) : 0;
    }

    public CartPage openCart() {
        WaitUtil.click(btnCart);
        return new CartPage();
    }

    public SidebarSection clickBurger() {
        WaitUtil.waitForElementVisibility(btnBurger).click();
        return new SidebarSection();
    }
}
