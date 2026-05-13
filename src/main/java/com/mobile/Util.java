package com.mobile;

import org.openqa.selenium.OutputType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for common test operations
 *
 * @author Karla Ccallo
 * @version 2.0 - Using SLF4J for logging
 */
public class Util {
    private static final Logger logger = LoggerFactory.getLogger(Util.class);

    /**
     * Take screenshot and attach to Cucumber report
     */
    public static void takeScreenShoot() {
        try {
            if (!MobileDriverManager.isDriverInitialized()) {
                logger.warn("Driver not initialized. Cannot take screenshot.");
                return;
            }

            byte[] screenshot = MobileDriverManager.getDriver().getScreenshotAs(OutputType.BYTES);

            if (ManageScenario.getScenario() != null) {
                ManageScenario.getScenario().attach(screenshot, "image/jpeg", "screenshot");
                logger.debug("Screenshot attached to scenario report");
            } else {
                logger.warn("Scenario not available. Screenshot not attached.");
            }
        } catch (Exception e) {
            logger.error("Failed to take screenshot", e);
        }
    }

    /**
     * Get logger for a class
     * @param clazz class to get logger for
     * @return SLF4J Logger instance
     */
    public static Logger getLogger(Class<?> clazz) {
        return LoggerFactory.getLogger(clazz);
    }

    /**
     * Explicit wait using Thread.sleep
     * Note: Prefer WebDriverWait for synchronization
     * @param seconds time to wait in seconds
     */
    public static void explicitWait(int seconds) {
        try {
            logger.debug("Explicit wait: {} seconds", seconds);
            Thread.sleep((long) seconds * 1000);
        } catch (InterruptedException e) {
            logger.warn("Wait interrupted", e);
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Log step execution info
     * @param step step description
     */
    public static void logStep(String step) {
        logger.info(">>> STEP: {}", step);
    }

    /**
     * Log test case info
     * @param testCase test case description
     */
    public static void logTestCase(String testCase) {
        logger.info("=== TEST CASE: {} ===", testCase);
    }
}
