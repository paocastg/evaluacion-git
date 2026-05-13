package com.bdd.glue;

import com.bdd.step.LoginStep;
import com.mobile.ManageScenario;
import com.mobile.MobileDriverManager;
import com.mobile.Util;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.es.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Login Feature Glue Steps - Cucumber step definitions for login feature
 * Handles Both English and Spanish BDD steps
 *
 * @author Karla Ccallo
 * @version 2.0 - Improved hooks and error handling
 */
public class LoginGlue {
    private static final Logger logger = LoggerFactory.getLogger(LoginGlue.class);


    private LoginStep loginStep;

    private Scenario scenario;

    /**
     * Before Hook - Setup before each scenario
     * Initializes scenario context for screenshot attachment
     * @param scenario Cucumber scenario object
     */
    @Before
    public void beforeScenario(Scenario scenario) {
        try {
            this.scenario = scenario;
            ManageScenario.setScenario(this.scenario);
            logger.info("========== STARTING SCENARIO: {} ==========", scenario.getName());
            logger.debug("Scenario tags: {}", scenario.getSourceTagNames());
        } catch (Exception e) {
            logger.error("Error in beforeScenario hook", e);
            throw new RuntimeException("beforeScenario failed", e);
        }
    }

    /**
     * After Hook - Teardown after each scenario
     * Takes screenshot on failure and cleans up driver
     */
    @After
    public void afterScenario() {
        try {
            if (this.scenario != null && this.scenario.isFailed()) {
                logger.warn("Scenario FAILED: {}", this.scenario.getName());
                Util.takeScreenShoot();
            } else {
                logger.info("Scenario PASSED: {}", this.scenario.getName());
            }

            // Cleanup driver
            if (MobileDriverManager.isDriverInitialized()) {
                MobileDriverManager.quitDriver();
                logger.info("Driver closed successfully");
            }

            logger.info("========== FINISHED SCENARIO: {} ==========\n", this.scenario.getName());
        } catch (Exception e) {
            logger.error("Error in afterScenario hook", e);
        }
    }

    /**
     * Step: Application is running in SauceLabs Demo App
     * Initializes the mobile driver
     */
    @Given("^que me encuentro en la aplicacion SauceLabsDemo$")
    public void que_me_encuentro_en_la_aplicacion() {
        try {
            logger.info("Initializing Appium Driver");
            MobileDriverManager.setMobileDriver();
            logger.info("Appium Driver initialized successfully");
        } catch (Exception e) {
            logger.error("Failed to initialize Appium Driver", e);
            throw new RuntimeException("Driver initialization failed", e);
        }
    }

    /**
     * Step: Navigate to menu option
     * Spanish: "Cuando ingreso al Menu {string}"
     * @param sMenu menu option text
     */
    @Cuando("ingreso al Menu {string}")
    public void ingresoAlMenu(String sMenu) {
        try {
            logger.info("Navigating to menu: {}", sMenu);
            loginStep.clicSeleccionarOpcion(sMenu);
        } catch (Exception e) {
            logger.error("Failed to navigate to menu: {}", sMenu, e);
            throw new RuntimeException("Menu navigation failed", e);
        }
    }

    /**
     * Step: Validate screen is displayed
     * Spanish: "Y me muestra la pantalla de {string}"
     * @param sTitulo screen title
     */
    @Y("me muestra la pantalla de {string}")
    public void meMuestraLaPantallaDe(String sTitulo) {
        try {
            logger.info("Validating screen: {}", sTitulo);
            loginStep.validarPantalla(sTitulo);
        } catch (Exception e) {
            logger.error("Failed to validate screen: {}", sTitulo, e);
            throw new RuntimeException("Screen validation failed", e);
        }
    }

    /**
     * Step: Enter username
     * Spanish: "E ingreso mi usuario {string}"
     * @param sUsername username/email
     */
    @E("ingreso mi usuario {string}")
    public void ingresoMiUsuario(String sUsername) {
        try {
            logger.info("Entering username");
            loginStep.ingresarUsuario(sUsername);
        } catch (Exception e) {
            logger.error("Failed to enter username", e);
            throw new RuntimeException("Username entry failed", e);
        }
    }

    /**
     * Step: Enter password
     * Spanish: "E ingreso mi password {string}"
     * @param sUserPass password
     */
    @E("ingreso mi password {string}")
    public void ingresoMiPassword(String sUserPass) {
        try {
            logger.info("Entering password");
            loginStep.ingresarPassword(sUserPass);
        } catch (Exception e) {
            logger.error("Failed to enter password", e);
            throw new RuntimeException("Password entry failed", e);
        }
    }

    /**
     * Step: Click login button
     * Spanish: "Y presiono Login"
     */
    @Y("^presiono Login$")
    public void presionoLogin() {
        try {
            logger.info("Clicking login button");
            loginStep.clicBotonLogin();
        } catch (Exception e) {
            logger.error("Failed to click login button", e);
            throw new RuntimeException("Login click failed", e);
        }
    }

}
