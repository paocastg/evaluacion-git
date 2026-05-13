package com.bdd.glue;

import com.bdd.step.CatalogStep;
import com.mobile.Util;
import io.cucumber.java.es.Y;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Catalog Feature Glue Steps - Cucumber step definitions for catalog feature
 *
 * @author Karla Ccallo
 * @version 2.0 - Improved logging and error handling
 */
public class CatalogGlue {
    private static final Logger logger = LoggerFactory.getLogger(CatalogGlue.class);


    private CatalogStep catalogStep;

    /**
     * Step: Validate catalog screen displays
     * Spanish: "deberia mostrarme la pantalla de catalogo de productos {string}"
     * @param sTitulo screen title to validate
     */
    @Y("deberia mostrarme la pantalla de catalogo de productos {string}")
    public void meMuestraLaPantallaDe(String sTitulo) {
        try {
            logger.info("Validating catalog screen: {}", sTitulo);
            boolean isValid = catalogStep.validarPantalla(sTitulo);

            if (!isValid) {
                Util.takeScreenShoot();
            }

            Assert.assertTrue("Catalog screen not displayed: " + sTitulo, isValid);
            logger.info("Catalog screen validation passed");
        } catch (AssertionError e) {
            logger.error("Catalog screen validation failed", e);
            throw e;
        }
    }
}
