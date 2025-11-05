package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import questions.ElementContainsText;
import tasks.common.ClickElement;
import ui.OnboardingPage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class OnboardingStepDefinitions {

    @Then("el usaurio valida el mensaje {string}")
    public void elUsaurioValidaElMensaje(String mensaje) {

        theActorInTheSpotlight().should(seeThat(
                        ElementContainsText.contains(OnboardingPage.MODAL_ONBOARDING, mensaje, 30),
                        is(true)
                )
        );
    }

    @And("el usuario hace clic en Solicitar Retiro")
    public void elUsuarioHaceClicEnSolicitarRetiro() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(OnboardingPage.BUTTON_SOLICITAR_RETIRO,false)
        );
    }


    @And("el usuario hace clic en Ingresar del OnBoarding")
    public void elUsuarioHaceClicEnIngresarDelOnBoarding() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(OnboardingPage.BUTTON_INGRESAR,false));
    }
}
