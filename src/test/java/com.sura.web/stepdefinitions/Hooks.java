package com.sura.web.stepdefinitions;

import io.cucumber.java.Before;
import net.serenitybdd.model.environment.ConfiguredEnvironment;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;

import static drivers.AWSDeviceFarmDriverFactory.createRemoteDriver;
import static drivers.LocalDriverFactory.createLocalDriver;

public class Hooks {
    private static final EnvironmentVariables environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();
    private static final String BROWSER = environmentVariables.getProperty("browser");

    @Before
    public void setTheStage() throws Exception {
        WebDriver driver;
        String executionEnv = System.getenv("EXECUTION_ENV");
        if ("AWS".equalsIgnoreCase(executionEnv)) {
            driver = createRemoteDriver(BROWSER);
        } else {
            driver = createLocalDriver(BROWSER);
        }
        OnStage.setTheStage(Cast.whereEveryoneCan(BrowseTheWeb.with(driver)));
    }
}