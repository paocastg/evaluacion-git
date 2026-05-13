package com.mobile;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Locale;
import java.util.Objects;

/**
 * Singleton Thread-Safe Mobile Driver Manager
 * Manages Appium WebDriver lifecycle with proper initialization and cleanup
 *
 * @author Karla Ccallo
 * @version 2.0 - Refactored for Appium 2.x compatibility
 */
public class MobileDriverManager {
    private static final Logger logger = LoggerFactory.getLogger(MobileDriverManager.class);
    private static final Object LOCK = new Object();

    @Getter(AccessLevel.PRIVATE)
    @Setter(AccessLevel.PRIVATE)
    private static AppiumDriver driver;

    private static String appiumServerUrl;

    /**
     * Initialize Appium Driver with platform-specific configuration
     * Thread-safe initialization ensures single driver instance
     */
    public static void setMobileDriver() {
        synchronized (LOCK) {
            if (driver != null) {
                logger.warn("Driver already initialized. Returning existing instance.");
                return;
            }

            try {
                DesiredCapabilities desiredCapabilities = ConfigurationManager.getCapabilities();
                appiumServerUrl = ConfigurationManager.getAppiumServerUrl();

                logger.info("Initializing Appium Driver with server URL: {}", appiumServerUrl);
                logger.debug("Capabilities: {}", desiredCapabilities);

                String platformName = (String) desiredCapabilities.getCapability("platformName");
                Objects.requireNonNull(platformName, "platformName cannot be null");

                switch (platformName.toUpperCase(Locale.ROOT)) {
                    case "ANDROID":
                        driver = new AndroidDriver(new URL(appiumServerUrl), desiredCapabilities);
                        logger.info("Android Driver initialized successfully");
                        break;

                    case "IOS":
                        driver = new IOSDriver(new URL(appiumServerUrl), desiredCapabilities);
                        logger.info("iOS Driver initialized successfully");
                        break;

                    default:
                        throw new IllegalArgumentException("Unsupported platform: " + platformName);
                }

                // Set implicit and explicit timeouts
                int implicitTimeout = ConfigurationManager.getImplicitTimeout();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitTimeout));

                logger.info("Driver initialized with implicit timeout: {} seconds", implicitTimeout);

            } catch (MalformedURLException e) {
                logger.error("Invalid Appium server URL", e);
                throw new RuntimeException("Failed to initialize driver: Invalid URL", e);
            } catch (Exception e) {
                logger.error("Failed to initialize Appium Driver", e);
                throw new RuntimeException("Failed to initialize driver", e);
            }
        }
    }

    /**
     * Get the current Appium Driver instance
     * @return AppiumDriver instance
     * @throws IllegalStateException if driver is not initialized
     */
    public static AppiumDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("Driver not initialized. Call setMobileDriver() first.");
        }
        return driver;
    }

    /**
     * Safely quit and cleanup the driver
     * Terminates app before quitting driver
     */
    public static void quitDriver() {
        synchronized (LOCK) {
            if (driver == null) {
                logger.debug("Driver already quit or was never initialized");
                return;
            }

            try {

                logger.info("Quitting Appium Driver");
                driver.quit();
                logger.info("Driver quit successfully");

            } catch (Exception e) {
                logger.error("Error while quitting driver", e);
            } finally {
                driver = null;
            }
        }
    }

    /**
     * Check if driver is initialized
     * @return true if driver is active, false otherwise
     */
    public static boolean isDriverInitialized() {
        return driver != null;
    }

    /**
     * Restart the driver (quit current and initialize new)
     */
    public static void restartDriver() {
        logger.info("Restarting Appium Driver");
        quitDriver();
        setMobileDriver();
        logger.info("Driver restarted successfully");
    }
}
