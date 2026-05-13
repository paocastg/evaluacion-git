package com.bdd.view;

import com.mobile.MobileBase;
import com.mobile.Util;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Login View - Page Object for Login page
 * Contains all elements and actions related to login functionality
 *
 * @author Karla Ccallo
 * @version 2.0 - Appium 2.x compatible
 */
public class LoginView extends MobileBase {
    private static final Logger logger = LoggerFactory.getLogger(LoginView.class);

    // ============= ELEMENTS =============

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='open menu']/android.widget.ImageView")
    @iOSXCUITFindBy(accessibility = "tab bar option menu")
    private WebElement btnMenu;

    @AndroidFindBy(accessibility = "Username input field")
    @iOSXCUITFindBy(accessibility = "Username input field")
    private WebElement txtUserName;

    @AndroidFindBy(accessibility = "Password input field")
    @iOSXCUITFindBy(accessibility = "Password input field")
    private WebElement txtPassword;

    @AndroidFindBy(accessibility = "Login button")
    @iOSXCUITFindBy(accessibility = "Login button")
    private WebElement btnLogin;

    // Constants for XPath locators
    private static final String MENU_OPTION_XPATH = "//android.widget.TextView[@text='%s']";
    private static final String TITLE_XPATH = "//android.widget.TextView[@text='%s']";

    // ============= ACTIONS =============

    /**
     * Select option from menu
     * @param sMenu menu option text
     */
    public void seleccionarOpcionMenu(String sMenu) {
        try {
            logger.info("Selecting menu option: {}", sMenu);

            // Click menu button
            clickElement(waitUntilElementClickable(btnMenu, 10));
            Util.takeScreenShoot();

            // Select menu option
            String xPath = String.format(MENU_OPTION_XPATH, sMenu);
            WebElement option = getMobileElementByXPath(xPath);
            clickElement(option);

            logger.info("Menu option '{}' selected successfully", sMenu);
        } catch (Exception e) {
            logger.error("Failed to select menu option: {}", sMenu, e);
            throw new RuntimeException("Menu selection failed", e);
        }
    }

    /**
     * Validate if a title/screen is visible
     * @param sTitulo title text to validate
     * @return true if title is visible, false otherwise
     */
    public boolean validarPantalla(String sTitulo) {
        try {
            logger.info("Validating screen title: {}", sTitulo);
            String xPath = String.format(TITLE_XPATH, sTitulo);
            WebElement titleElement = getMobileElementByXPath(xPath);
            boolean isVisible = isObjectVisibleBySeconds(titleElement, 4);

            if (isVisible) {
                logger.info("Screen title '{}' validated successfully", sTitulo);
            } else {
                logger.warn("Screen title '{}' not visible", sTitulo);
            }
            return isVisible;
        } catch (Exception e) {
            logger.error("Failed to validate screen title: {}", sTitulo, e);
            return false;
        }
    }

    /**
     * Enter username
     * @param email username/email to enter
     */
    public void typeUserName(String email) {
        try {
            logger.info("Entering username: {}", email);
            waitUntilElementClickable(txtUserName, 10);
            sendKey(txtUserName, email);
            logger.info("Username entered successfully");
        } catch (Exception e) {
            logger.error("Failed to enter username", e);
            throw new RuntimeException("Username input failed", e);
        }
    }

    /**
     * Enter password
     * @param password password to enter
     */
    public void typePassword(String password) {
        try {
            logger.info("Entering password");
            waitUntilElementClickable(txtPassword, 10);
            sendKey(txtPassword, password);

            // Click login title to dismiss keyboard
            String loginTitleXPath = String.format(TITLE_XPATH, "Login");
            WebElement loginTitle = getMobileElementByXPath(loginTitleXPath);
            clickElement(loginTitle);

            logger.info("Password entered successfully");
        } catch (Exception e) {
            logger.error("Failed to enter password", e);
            throw new RuntimeException("Password input failed", e);
        }
    }

    /**
     * Click login button
     */
    public void clicBotonLogin() {
        try {
            logger.info("Clicking login button");
            waitUntilElementClickable(btnLogin, 10);
            Util.takeScreenShoot();
            clickElement(btnLogin);
            logger.info("Login button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click login button", e);
            throw new RuntimeException("Login click failed", e);
        }
    }

}
