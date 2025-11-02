package com.saucedemo.driver;

import com.saucedemo.config.Config;
import com.saucedemo.config.ConfigLoader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class SetupDriver {
    private static final Logger log = LoggerFactory.getLogger(SetupDriver.class);

    public static WebDriver create() {
        Config cfg = ConfigLoader.getConfig();

        String browser = System.getProperty("browser",
                cfg.getDefaultBrowser() != null ? cfg.getDefaultBrowser() : "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        log.info("Creating WebDriver: browser={}, headless={}", browser, headless);

        WebDriver driver;
        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions ff = new FirefoxOptions();
                if (headless)
                    ff.addArguments("-headless");
                driver = new FirefoxDriver(ff);
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless)
                    edgeOptions.addArguments("--headless=new");
                driver = new EdgeDriver(edgeOptions);
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
//                ch.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                if (headless)
                    chromeOptions.addArguments("--headless=new");
                chromeOptions.addArguments(
                        "--incognito",
                        "--start-maximized");
                driver = new ChromeDriver(chromeOptions);
        }

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(cfg.getPageLoadTimeoutSeconds()));
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(cfg.getImplicitWaitSeconds()));
        return driver;
    }
}
