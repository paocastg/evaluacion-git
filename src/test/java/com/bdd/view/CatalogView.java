package com.bdd.view;

import com.mobile.MobileBase;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Catalog View - Page Object for Product Catalog page
 * Contains all elements and actions related to product catalog
 *
 * @author Karla Ccallo
 * @version 2.0 - Appium 2.x compatible
 */
public class CatalogView extends MobileBase {
    private static final Logger logger = LoggerFactory.getLogger(CatalogView.class);

    // ============= ELEMENTS =============

    @AndroidFindBy(accessibility = "Add To Cart button")
    @iOSXCUITFindBy(accessibility = "Add To Cart button")
    private WebElement btnAddToCart;

    // Constants for XPath locators
    private static final String PRODUCT_TITLE_XPATH = "//android.widget.TextView[@text='%s']";

    // ============= ACTIONS =============

    /**
     * Validate if a screen/page title is visible
     * @param sTitulo title text to validate
     * @return true if title is visible, false otherwise
     */
    public boolean validarPantalla(String sTitulo) {
        try {
            logger.info("Validating catalog screen title: {}", sTitulo);
            String xPath = String.format(PRODUCT_TITLE_XPATH, sTitulo);
            WebElement titleElement = getMobileElementByXPath(xPath);
            boolean isVisible = isObjectVisibleBySeconds(titleElement, 2);

            if (isVisible) {
                logger.info("Catalog screen title '{}' found successfully", sTitulo);
            } else {
                logger.warn("Catalog screen title '{}' not visible", sTitulo);
            }
            return isVisible;
        } catch (Exception e) {
            logger.error("Failed to validate catalog screen title: {}", sTitulo, e);
            return false;
        }
    }

    /**
     * Click add to cart button
     */
    public void clickAddToCart() {
        try {
            logger.info("Clicking add to cart button");
            clickElement(waitUntilElementClickable(btnAddToCart, 10));
            logger.info("Add to cart button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click add to cart button", e);
            throw new RuntimeException("Add to cart action failed", e);
        }
    }

    /**
     * Get add to cart button element
     * @return WebElement of add to cart button
     */
    public WebElement getAddToCartButton() {
        return btnAddToCart;
    }
}
