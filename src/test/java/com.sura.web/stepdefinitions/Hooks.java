package com.sura.web.stepdefinitions;

import io.cucumber.java.Before;
import net.serenitybdd.model.environment.ConfiguredEnvironment;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import net.thucydides.model.util.EnvironmentVariables;

import static drivers.AWSDeviceFarmDriverFactory.createRemoteDriver;


public class Hooks {
    private static final EnvironmentVariables environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();
    //private static final String BROWSER_DRIVER = environmentVariables.getProperty("webdriver.driver");
    private static final String BROWSER = environmentVariables.getProperty("browser");

    @Before
    public void setTheStage() throws Exception {
        OnStage.setTheStage(Cast.whereEveryoneCan(BrowseTheWeb.with(createRemoteDriver(BROWSER))));
    }
}



