package com.bdd.step;

import com.bdd.view.LoginView;
import com.mobile.Util;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Login Step Definitions - Implements login feature steps
 *
 * @author Karla Ccallo
 * @version 2.0 - Improved logging and error handling
 */
public class LoginStep {
    private static final Logger logger = LoggerFactory.getLogger(LoginStep.class);

    /**
     * Create new instance of LoginView
     * @return LoginView page object
     */
    private LoginView loginSauceView() {
        return new LoginView();
    }

    /**
     * Step: Select menu option
     * @param sMenu menu option text
     */

    public void clicSeleccionarOpcion(String sMenu) {
        try {
            logger.info("Step: Selecting menu option: {}", sMenu);
            loginSauceView().seleccionarOpcionMenu(sMenu);
        } catch (Exception e) {
            logger.error("Failed to select menu option", e);
            throw new RuntimeException("Menu selection failed", e);
        }
    }

    /**
     * Step: Validate screen/page title
     * @param sTitulo screen title to validate
     */

    public void validarPantalla(String sTitulo) {
        try {
            logger.info("Step: Validating screen title: {}", sTitulo);
            boolean screenValid = loginSauceView().validarPantalla(sTitulo);
            Assert.assertTrue("Screen title '" + sTitulo + "' not found", screenValid);
            Util.takeScreenShoot();
            logger.info("Screen validated successfully");
        } catch (AssertionError e) {
            logger.error("Screen validation failed", e);
            Util.takeScreenShoot();
            throw e;
        }
    }

    /**
     * Step: Enter username
     * @param sUsername username/email to enter
     */

    public void ingresarUsuario(String sUsername) {
        try {
            logger.info("Step: Entering username");
            loginSauceView().typeUserName(sUsername);
        } catch (Exception e) {
            logger.error("Failed to enter username", e);
            throw new RuntimeException("Username entry failed", e);
        }
    }

    /**
     * Step: Enter password
     * @param sUserPass password to enter
     */

    public void ingresarPassword(String sUserPass) {
        try {
            logger.info("Step: Entering password");
            loginSauceView().typePassword(sUserPass);
        } catch (Exception e) {
            logger.error("Failed to enter password", e);
            throw new RuntimeException("Password entry failed", e);
        }
    }

    /**
     * Step: Click login button
     */

    public void clicBotonLogin() {
        try {
            logger.info("Step: Clicking login button");
            loginSauceView().clicBotonLogin();
        } catch (Exception e) {
            logger.error("Failed to click login button", e);
            throw new RuntimeException("Login click failed", e);
        }
    }

}
