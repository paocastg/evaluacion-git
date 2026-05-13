package com.bdd.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Cucumber Test Runner - Main test executor for BDD scenarios
 * Configures Cucumber behavior and report generation
 * 
 * @author Karla Ccallo
 * @version 2.0 - Updated for Cucumber 7.x
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        // Plugin configuration for reports
        plugin = {
                "pretty",
                "json:target/build/cucumber.json",
                "html:target/build/cucumber.html",
                "junit:target/build/cucumber.xml"
        },

        // Step definitions and features locations
        glue = "com.bdd.glue",
        features = "src/test/resources/features",

        // Execution options
        stepNotifications = true,

        // Default tag filter - Can be overridden with -Dcucumber.filter.tags
        tags = "@login_sauce_exitoso"
)
public class RunnerTest {
    // This class is intentionally left empty
    // Cucumber runner is controlled by annotations above
    // To run specific tags: mvn clean verify -Dcucumber.filter.tags="@tag_name"
}
