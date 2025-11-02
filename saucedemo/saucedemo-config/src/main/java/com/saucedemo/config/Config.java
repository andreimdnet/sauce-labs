package com.saucedemo.config;

import lombok.Data;

@Data
public class Config {
    private String baseUrl;
    private String defaultBrowser;
    private int implicitWaitSeconds;
    private int explicitWaitSeconds;
    private int pageLoadTimeoutSeconds;
    private String screenshotsDir;
}
