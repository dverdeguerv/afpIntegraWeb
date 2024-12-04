package com.sura.web.stepdefinitions;

import io.cucumber.java.Before;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnlineCast;

import java.net.MalformedURLException;

import static drivers.AWSDeviceFarmDriverFactory.createRemoteDriver;

//import static drivers.AWSDeviceFarmDriverFactory.createRemoteDriver;


public class Hooks {

    @Before
    public void setTheStage() throws Exception {
        OnStage.setTheStage(Cast.whereEveryoneCan(BrowseTheWeb.with(createRemoteDriver("chrome"))));
    }

//    @Before
//    public void setTheStage() {
//        OnStage.setTheStage(new OnlineCast());
//    }
}


