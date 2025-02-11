package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import tasks.changeFund.*;
import tasks.login.ButtonEnter;
import tasks.login.InputUser;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ChangeFundStepDefinitions {

    @And("el usuario hace clic en el botón Mis trámites del menu")
    public void elUsuarioIngresaElNombreDeUsuario() {
        theActorInTheSpotlight().attemptsTo(new ButtonMyProcedures());
    }

    @And("el usuario hace clic en el botón Cambia tu tipo de fondo")
    public void elUsuarioHaceClicEnElBotónCambiaTuTipoDeFondo() {
        theActorInTheSpotlight().attemptsTo(new ButtonChangeTypeFund());
    }

    @Then("el usuario se encuentra en la página de consideraciones")
    public void elUsuarioSeEncuentraEnLaPáginaDeConsideraciones() {
    }

    @And("el usaurio hace clic en el botón Sí, empecemos")
    public void elUsaurioHaceClicEnElBotónSíEmpecemos() {
        theActorInTheSpotlight().attemptsTo(new ButtonYesLetStart());
    }

    @And("el usuario elige en tipo de fondo {string} el nuevo fondo {string}")
    public void elUsuarioEligeEnTipoDeFondoElNuevoFondo(String fund_type, String fund) {
        theActorInTheSpotlight().attemptsTo(SelectTypeFundAndFund.withData(fund_type,fund));
    }

    @And("el usuario hace clic en el botón Continuar")
    public void elUsuarioHafeClicEnElBotónContinuar() {
        theActorInTheSpotlight().attemptsTo(new ButtonContinue());
    }

    @Then("el usuario valida el resumen")
    public void elUsuarioValidaElResumen() {
    }

    @And("el usuario acepta los términos y condiciones")
    public void elUsuarioAceptaLosTérminosYCondiciones() {
        theActorInTheSpotlight().attemptsTo(new CheckTermsAndConditions());
    }

    @And("el usuario hace clic en el botón Continuar para enviar el código de seguridad")
    public void elUsuarioHaceClicEnElBotónContinuarParaEnviarElCódigoDeSeguridad() {
    }

    @And("el usuario ingresa el código de seguridad obtenido")
    public void elUsuarioIngresaElCódigoDeSeguridadObtenido() {

    }
}
