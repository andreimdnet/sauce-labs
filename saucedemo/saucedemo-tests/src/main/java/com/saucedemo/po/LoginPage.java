package com.saucedemo.po;

import com.saucedemo.config.ConfigLoader;
import com.saucedemo.config.Credentials;
import com.saucedemo.utils.WaitUtil;
import org.openqa.selenium.By;

public class LoginPage {
    private final By inputUsername = By.cssSelector("#user-name");
    private final By inputPassword = By.cssSelector("#password");
    private final By buttonLogin = By.cssSelector("#login-button");

    private final By iconErrorUsername = By.cssSelector("#user-name + svg");
    private final By iconErrorPassword = By.cssSelector("#user-name + svg");
    private final By labelErrorMessage = By.cssSelector("[data-test='error']");
    private final By buttonCloseError = By.cssSelector("button[class='error-button'] > svg");

    public void login(String username, String password) {
        typeUsername(username);
        typePassword(password);
        clickLogin();
    }

    public LoginPage typeUsername(String user) {
        WaitUtil.type(inputUsername, user);
        return this;
    }

    public LoginPage typePassword(String pass) {
        WaitUtil.type(inputPassword, pass);
        return this;
    }

    public void clickLogin() {
        WaitUtil.click(buttonLogin);
    }

    public void loginWithJsonCredentials() {
        Credentials creds = ConfigLoader.getCredentials("standard_user");
        login(creds.getUsername(), creds.getPassword());
    }

    public void loginWithJsonCredentials(String userKey) {
        Credentials creds = ConfigLoader.getCredentials(userKey);
        login(creds.getUsername(), creds.getPassword());
    }

    public String getErrorMessage() {
        return WaitUtil.waitForElementVisibility(labelErrorMessage).getText();
    }

    public boolean containsUsernameErrorIcon() {
        return WaitUtil.isElementVisible(iconErrorUsername);
    }

    public boolean containsPasswordErrorIcon() {
        return WaitUtil.isElementVisible(iconErrorPassword);
    }

    public boolean containsErrorMessage() {
        return WaitUtil.isElementVisible(labelErrorMessage);
    }

    public void clickCloseErrMsg() {
        WaitUtil.waitForElementVisibility(buttonCloseError).click();
    }
}
