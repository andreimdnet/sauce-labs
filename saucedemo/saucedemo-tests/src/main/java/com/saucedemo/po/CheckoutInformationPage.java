package com.saucedemo.po;

import com.saucedemo.utils.WaitUtil;
import org.openqa.selenium.By;

public class CheckoutInformationPage {
    public final HeaderSection headerSection = new HeaderSection();
    private final By firstName = By.cssSelector("#first-name");
    private final By lastName = By.cssSelector("#last-name");
    private final By postalCode = By.cssSelector("#postal-code");
    private final By cancel = By.cssSelector("#cancel");
    private final By proceed = By.cssSelector("#continue");

    public CheckoutInformationPage typeFirstName(String fName) {
        WaitUtil.type(firstName, fName);
        return this;
    }

    public CheckoutInformationPage typeLastName(String lName) {
        WaitUtil.type(lastName, lName);
        return this;
    }

    public CheckoutInformationPage typePostalCode(String pCode) {
        WaitUtil.type(postalCode, pCode);
        return this;
    }

    public ProductsPage cancel() {
        WaitUtil.click(cancel);
        return new ProductsPage();
    }

    public CheckoutOverviewPage proceed() {
        WaitUtil.click(proceed);
        return new CheckoutOverviewPage();
    }
}
