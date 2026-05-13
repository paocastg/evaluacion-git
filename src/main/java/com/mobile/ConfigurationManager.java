package com.mobile;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration Manager - Centralized configuration management
 * Loads properties from android.properties file
 *
 * @author Karla Ccallo
 * @version 1.0
 */
public class ConfigurationManager {
    private static final Logger logger = LoggerFactory.getLogger(ConfigurationManager.class);
    private static Properties properties;
    private static final String CONFIG_FILE = "android.properties";

    static {
        loadProperties();
    }

    /**
     * Load properties from configuration file
     */
    private static void loadProperties() {
        properties = new Properties();
        try (InputStream input = ConfigurationManager.class.getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {

            if (input == null) {
                logger.warn("Configuration file '{}' not found. Using default values.", CONFIG_FILE);
                return;
            }

            properties.load(input);
            logger.info("Configuration loaded successfully from: {}", CONFIG_FILE);

        } catch (IOException e) {
            logger.error("Error loading configuration file: {}", CONFIG_FILE, e);
        }
    }

    /**
     * Get property value with default fallback
     */
    private static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Create DesiredCapabilities for Android device
     */
    public static DesiredCapabilities getCapabilities() {
        DesiredCapabilities caps = new DesiredCapabilities();

        // Platform Configuration
        caps.setCapability("platformName", getProperty("appium.device.platformName", "Android"));
        caps.setCapability("platformVersion", getProperty("appium.device.platformVersion", "10"));
        caps.setCapability("automationName", getProperty("appium.device.automationName", "UiAutomator2"));

        // Device Configuration
        caps.setCapability("deviceName", getProperty("appium.device.deviceName", "SAMSUNG"));
        caps.setCapability("udid", getProperty("appium.device.udid", ""));

        // Application Configuration
        String appPackage = getProperty("appium.app.package", "com.saucelabs.mydemoapp.rn");
        String appActivity = getProperty("appium.app.activity", "com.saucelabs.mydemoapp.rn.MainActivity");

        caps.setCapability("appium:appPackage", appPackage);
        caps.setCapability("appium:appActivity", appActivity);

        // Optional: Set app path if provided
        String appPath = getProperty("appium.app.path", "");
        if (!appPath.isEmpty() && !appPath.contains("${")) {
            caps.setCapability("app", appPath);
        }

        // Driver Capabilities
        caps.setCapability("noReset", Boolean.parseBoolean(
                getProperty("appium.device.noReset", "true")));
        caps.setCapability("autoGrantPermissions", Boolean.parseBoolean(
                getProperty("appium.device.autoGrantPermissions", "true")));
        caps.setCapability("clearSystemFiles", Boolean.parseBoolean(
                getProperty("appium.device.clearSystemFiles", "false")));

        logger.debug("DesiredCapabilities created with appPackage: {}, appActivity: {}",
                appPackage, appActivity);

        return caps;
    }

    /**
     * Get Appium server URL
     */
    public static String getAppiumServerUrl() {
        String url = getProperty("appium.server.url", "http://127.0.0.1:4723");
        logger.debug("Appium Server URL: {}", url);
        return url;
    }

    /**
     * Get application package name
     */
    public static String getAppPackage() {
        return getProperty("appium.app.package", "com.saucelabs.mydemoapp.rn");
    }

    /**
     * Get implicit wait timeout in seconds
     */
    public static int getImplicitTimeout() {
        return Integer.parseInt(getProperty("appium.timeout.implicit", "30"));
    }

    /**
     * Get explicit wait timeout in seconds
     */
    public static int getExplicitTimeout() {
        return Integer.parseInt(getProperty("appium.timeout.explicit", "30"));
    }

    /**
     * Check if screenshots should be taken
     */
    public static boolean shouldTakeScreenshots() {
        return Boolean.parseBoolean(getProperty("appium.test.takeScreenshots", "true"));
    }

    /**
     * Get test language
     */
    public static String getTestLanguage() {
        return getProperty("appium.test.language", "es");
    }
}

