package com.saucedemo.base;

import com.saucedemo.config.Config;
import com.saucedemo.config.ConfigLoader;
import com.saucedemo.driver.ManageDriver;
import com.saucedemo.driver.SetupDriver;
import com.saucedemo.utils.TestUtil;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.nio.file.Path;
import java.nio.file.Paths;

public abstract class BaseTest {
    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected Config cfg;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        cfg = ConfigLoader.getConfig();
        TestUtil.reset();

        WebDriver driver = SetupDriver.create();
        ManageDriver.setDriver(driver);

        log.info("Starting test: {} -> Navigating to {}", this.getClass().getSimpleName(), cfg.getBaseUrl());
        driver.get(cfg.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (!result.isSuccess()) {
                Path screenshotsDir = Paths.get(cfg.getScreenshotsDir());
                ManageDriver.takeScreenshot(screenshotsDir, result.getMethod().getMethodName());
            }
        } catch (Exception e) {
            log.error("Error during teardown: {}", e.getMessage(), e);
        } finally {
            ManageDriver.quit();
            log.info("Finished test: {}", result.getMethod().getMethodName());
        }
    }

    @AfterClass(alwaysRun = true)
    public void cleanUpClass() {
        log.info("Completed all tests in {}", this.getClass().getSimpleName());
    }

}
