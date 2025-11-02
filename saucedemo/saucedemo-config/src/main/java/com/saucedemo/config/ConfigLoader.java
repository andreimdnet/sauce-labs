package com.saucedemo.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.Map;

public class ConfigLoader {
    private static final Logger log = LoggerFactory.getLogger(ConfigLoader.class);
    private static final String CONFIG_PATH = "/config/config.json";
    private static final String CREDENTIALS_PATH = "/config/credentials.json";

    private static Config config;
    private static Map<String, Credentials> credentialsMap;

    public static Config getConfig() {
        if (config == null) {
            config = readJson(CONFIG_PATH, Config.class);
            log.info("Loaded configuration: {}", config);
        }
        return config;
    }

    private static Map<String, Credentials> getAllCredentials() {
        if (credentialsMap == null) {
            credentialsMap = readJson(CREDENTIALS_PATH, new TypeReference<>() {});
            log.info("Loaded {} credential profiles.", credentialsMap.size());
        }
        return credentialsMap;
    }

    public static Credentials getCredentials(String key) {
        Map<String, Credentials> all = getAllCredentials();
        Credentials creds = all.get(key);
        if (creds == null) {
            throw new IllegalArgumentException("No credentials found for key: " + key);
        }
        log.info("Loaded credentials for user key '{}'", key);
        return creds;
    }

    private static <T> T readJson(String resourcePath, Class<T> clazz) {
        try (InputStream is = ConfigLoader.class.getResourceAsStream(resourcePath)) {
            if (is == null) throw new IllegalStateException("Resource not found: " + resourcePath);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(is, clazz);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read " + resourcePath, e);
        }
    }

    private static <T> T readJson(String resourcePath, TypeReference<T> typeRef) {
        try (InputStream is = ConfigLoader.class.getResourceAsStream(resourcePath)) {
            if (is == null) throw new IllegalStateException("Resource not found: " + resourcePath);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(is, typeRef);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read " + resourcePath, e);
        }
    }
}