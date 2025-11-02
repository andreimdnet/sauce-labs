package com.saucedemo.driver;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ManageDriver {
    private static final Logger log = LoggerFactory.getLogger(ManageDriver.class);
    private static final ThreadLocal<WebDriver> THREAD_LOCAL_DRIVER = new ThreadLocal<>();

    public static void setDriver(WebDriver driver) {
        THREAD_LOCAL_DRIVER.set(driver);
    }

    public static WebDriver getDriver() {
        WebDriver d = THREAD_LOCAL_DRIVER.get();
        if (d == null)
            throw new IllegalStateException("WebDriver not initialized for this thread.");
        return d;
    }

    public static void quit() {
        WebDriver d = THREAD_LOCAL_DRIVER.get();
        if (d != null) {
            log.info("Quitting WebDriver.");
            d.quit();
            THREAD_LOCAL_DRIVER.remove();
        }
    }

    public static Path takeScreenshot(Path targetDir, String nameHint) {
        try {
            WebDriver d = getDriver();
            File src = ((TakesScreenshot) d).getScreenshotAs(OutputType.FILE);
            Files.createDirectories(targetDir);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
            Path dest = targetDir.resolve(nameHint + "_" + timestamp + ".png");
            Files.copy(src.toPath(), dest);
            log.info("Saved screenshot to {}", dest.toAbsolutePath());
            return dest;
        } catch (Exception e) {
            log.error("Failed to capture screenshot", e);
            return null;
        }
    }
}
