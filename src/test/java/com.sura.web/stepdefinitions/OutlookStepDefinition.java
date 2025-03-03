package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import tasks.dashboard.ButtonModal;
import tasks.resetPassword.ButtonResetPassword;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class OutlookStepDefinition {

    @And("el usuario cierra va ventana modal informativa")
    public void el_usuario_cierra_va_ventana_modal_informativa() {
        theActorInTheSpotlight().attemptsTo(ButtonModal.click());
    }



}
