package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import tasks.dashboard.CloseModalPresent;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class OutlookStepDefinitions {

    @And("el usuario cierra va ventana modal informativa")
    public void el_usuario_cierra_va_ventana_modal_informativa() {
        theActorInTheSpotlight().attemptsTo(CloseModalPresent.close());
    }

}
