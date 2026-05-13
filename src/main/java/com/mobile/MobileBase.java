package com.mobile;

import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Base Page Object class for all Mobile Pages
 * Provides common methods for element interaction and synchronization
 *
 * @author Karla Ccallo
 * @version 2.0 - Refactored for Appium 2.x and explicit waits
 */
public class MobileBase {
    private static final Logger logger = LoggerFactory.getLogger(MobileBase.class);

    /**
     * Initialize page elements using Appium PageFactory
     * Called by any page object extending MobileBase
     */
    public MobileBase() {
        try {
            PageFactory.initElements(new AppiumFieldDecorator(MobileDriverManager.getDriver()), this);
            logger.debug("PageFactory initialized for: {}", this.getClass().getSimpleName());
        } catch (Exception e) {
            logger.error("Failed to initialize PageFactory", e);
            throw new RuntimeException("Page initialization failed", e);
        }
    }

    /**
     * Wait for element visibility with explicit timeout
     * @param timeoutSeconds timeout in seconds
     * @param element WebElement to wait for
     * @return visible WebElement
     * @throws TimeoutException if element not visible within timeout
     */
    public WebElement waitUntilVisibilityElement(int timeoutSeconds, WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(MobileDriverManager.getDriver(),
                    Duration.ofSeconds(timeoutSeconds));
            logger.debug("Waiting for element visibility (timeout: {}s)", timeoutSeconds);
            return wait.until(ExpectedConditions.visibilityOf(element));
        } catch (TimeoutException e) {
            logger.error("Element not visible after {}s", timeoutSeconds, e);
            throw new TimeoutException("Element visibility timeout", e);
        }
    }

    /**
     * Check if element is visible with implicit wait
     * @param element WebElement to check
     * @param timeoutSeconds timeout in seconds
     * @return true if element is visible, false otherwise
     */
    public boolean isObjectVisibleBySeconds(WebElement element, long timeoutSeconds) {
        boolean isVisible = false;
        try {
            WebDriverWait wait = new WebDriverWait(MobileDriverManager.getDriver(),
                    Duration.ofSeconds(timeoutSeconds));
            wait.until(ExpectedConditions.visibilityOf(element));
            isVisible = element.isDisplayed();
            logger.debug("Element is visible: {}", isVisible);
        } catch (TimeoutException e) {
            logger.debug("Element not visible after {}s", timeoutSeconds);
            isVisible = false;
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            logger.debug("Element not found or stale: {}", e.getMessage());
            isVisible = false;
        }
        return isVisible;
    }

    /**
     * Find element by XPath
     * @param xPath XPath expression
     * @return WebElement found
     */
    public WebElement getMobileElementByXPath(String xPath) {
        try {
            logger.debug("Finding element by XPath: {}", xPath);
            return MobileDriverManager.getDriver().findElement(By.xpath(xPath));
        } catch (NoSuchElementException e) {
            logger.error("Element not found by XPath: {}", xPath, e);
            throw new NoSuchElementException("Element not found: " + xPath, e);
        }
    }

    /**
     * Click on element with visibility wait
     * @param element WebElement to click
     */
    public void clickElement(WebElement element) {
        try {
            waitUntilVisibilityElement(10, element);
            element.click();
            logger.debug("Element clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click element", e);
            throw new RuntimeException("Click action failed", e);
        }
    }

    /**
     * Send keys to element with visibility wait
     * @param element WebElement to input text
     * @param input text to send
     */
    public void sendKey(WebElement element, String input) {
        try {
            waitUntilVisibilityElement(10, element);
            element.clear();
            element.sendKeys(input);
            logger.debug("Text sent to element: {}", input.replaceAll(".", "*")); // Hide password-like input
        } catch (Exception e) {
            logger.error("Failed to send keys to element", e);
            throw new RuntimeException("SendKeys action failed", e);
        }
    }

    /**
     * Get text from element with visibility wait
     * @param element WebElement to get text from
     * @return element text
     */
    public String getText(WebElement element) {
        try {
            waitUntilVisibilityElement(10, element);
            String text = element.getText();
            logger.debug("Text retrieved from element: {}", text);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from element", e);
            throw new RuntimeException("GetText action failed", e);
        }
    }

    /**
     * Wait for element to be clickable
     * @param element WebElement to wait for
     * @param timeoutSeconds timeout in seconds
     * @return clickable WebElement
     */
    public WebElement waitUntilElementClickable(WebElement element, int timeoutSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(MobileDriverManager.getDriver(),
                    Duration.ofSeconds(timeoutSeconds));
            logger.debug("Waiting for element clickable (timeout: {}s)", timeoutSeconds);
            return wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (TimeoutException e) {
            logger.error("Element not clickable after {}s", timeoutSeconds, e);
            throw new TimeoutException("Element clickable timeout", e);
        }
    }

    /**
     * Sleep for specified milliseconds
     * @param milliseconds time to sleep
     */
    protected void sleep(long milliseconds) {
        try {
            logger.debug("Sleeping for {}ms", milliseconds);
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            logger.warn("Sleep interrupted", e);
            Thread.currentThread().interrupt();
        }
    }
}
