package com.bdd.step;

import com.bdd.view.CatalogView;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Catalog Step Definitions - Implements catalog feature steps
 *
 * @author Karla Ccallo
 * @version 2.0 - Improved logging and error handling
 */
public class CatalogStep {
    private static final Logger logger = LoggerFactory.getLogger(CatalogStep.class);

    /**
     * Create new instance of CatalogView
     * @return CatalogView page object
     */
    private CatalogView catalogSauceView() {
        return new CatalogView();
    }

    /**
     * Step: Validate catalog screen displays
     * @param sTitulo screen title/text to validate
     * @return true if screen found, false otherwise
     */

    public boolean validarPantalla(String sTitulo) {
        try {
            logger.info("Step: Validating catalog screen: {}", sTitulo);
            boolean result = catalogSauceView().validarPantalla(sTitulo);
            if (result) {
                logger.info("Catalog screen validated successfully");
            } else {
                logger.warn("Catalog screen validation failed");
            }
            return result;
        } catch (Exception e) {
            logger.error("Exception during catalog screen validation", e);
            return false;
        }
    }

    /**
     * Step: Click add to cart button
     */

    public void clickAddToCart() {
        try {
            logger.info("Step: Clicking add to cart button");
            catalogSauceView().clickAddToCart();
        } catch (Exception e) {
            logger.error("Failed to click add to cart button", e);
            throw new RuntimeException("Add to cart action failed", e);
        }
    }
}
