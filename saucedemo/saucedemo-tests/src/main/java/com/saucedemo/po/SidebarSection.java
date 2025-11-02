package com.saucedemo.po;

import com.saucedemo.utils.WaitUtil;
import org.openqa.selenium.By;

public class SidebarSection {
    private By buttonLogout = By.cssSelector("#logout_sidebar_link");

    public LoginPage clickLogout() {
        WaitUtil.waitForElementVisibility(buttonLogout);
        WaitUtil.isClickable(buttonLogout).click();
        return new LoginPage();
    }
}
