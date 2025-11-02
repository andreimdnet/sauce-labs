package com.saucedemo.utils;

import com.saucedemo.config.ConfigLoader;
import com.saucedemo.driver.ManageDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public class WaitUtil {

    private static FluentWait<WebDriver> buildFluentWait() {
        int seconds = ConfigLoader.getConfig().getExplicitWaitSeconds();
        return new FluentWait<>(ManageDriver.getDriver())
                .withTimeout(Duration.ofSeconds(seconds))
                .pollingEvery(Duration.ofMillis(250))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);
    }

    public static FluentWait<WebDriver> getFluentWait() {
        return buildFluentWait();
    }

    public static <T> T until(Function<WebDriver, T> condition) {
        return buildFluentWait().until(condition);
    }

    public static void waitForUrlToContain(String url) {
        buildFluentWait().until(driver -> Objects.requireNonNull(driver.getCurrentUrl()).contains(url));
    }

    public static WebElement waitForElementVisibility(By locator) {
        return buildFluentWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static List<WebElement> waitForElementsVisibility(By locator) {
        return buildFluentWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public static void refreshPage() {
        ManageDriver.getDriver().navigate().refresh();
    }

    public static boolean isElementVisible(By locator) {
        try {
            WebElement element = ManageDriver.getDriver().findElement(locator);
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    public static WebElement isClickable(By locator) {
        return buildFluentWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void type(By locator, CharSequence text) {
        WebElement el = waitForElementVisibility(locator);
        el.clear();
        el.sendKeys(text);
    }

    public static void click(By locator) {
        isClickable(locator).click();
    }

    public static void scrollIntoView(By locator) {
        WebDriver driver = ManageDriver.getDriver();
        WebElement element = driver.findElement(locator);
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'instant', block: 'center', inline: 'nearest'});",
                    element);
        } catch (Exception e) {
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            } catch (Exception ignored) {}
        }
    }

    public static void scrollIntoView(WebElement element) {
        WebDriver driver = ManageDriver.getDriver();
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'instant', block: 'center', inline: 'nearest'});",
                    element);
        } catch (Exception e) {
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            } catch (Exception ignored) {}
        }
    }

    public static void scrollThenClick(By locator) {
        scrollIntoView(locator);
        click(locator);
    }

    public static void waitForSidebarVisible() {
        By sidebar = By.cssSelector("div.bm-menu-wrap");

        buildFluentWait().until(driver -> {
            WebElement el = driver.findElement(sidebar);
            String transform = el.getCssValue("transform");
            boolean isDisplayed = el.isDisplayed();
            boolean fullyVisible = isDisplayed && (transform == null || transform.contains("(1, 0, 0, 1, 0, 0)"));
            return fullyVisible;
        });
    }
}
