package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import tasks.common.ClickElement;
import ui.DashboardPage;
import ui.VoluntaryContributionsPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class VoluntaryContributionsStepDefinitions {

    @And("el usuario selecciona la opción Abre o deposita a tu cuenta de Aportes Voluntarios")
    public void elusuarioseleccionalaopciónAbreodepositaatucuentadeAportesVoluntarios() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                DashboardPage.MY_PROCEDURES_OPTIONS_BUTTON,
                "Abre o deposita a tu cuenta de Aportes Voluntarios"));
    }

    @And("el usuario hace clic a Empecemos")
    public void elUsuarioHaceClicAEmpecemos() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(VoluntaryContributionsPage.LETS_BEGIN_BUTTON));
    }

    @And("el usuario selecciona Abrir Una Cuenta {string}")
    public void elUsuarioSeleccionaAbrirUnaCuenta(String tipo_cuenta) {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.SELECT_VOLUNTARYCONTRIBUTIONTYPE_BUTTON, tipo_cuenta));
    }
}
