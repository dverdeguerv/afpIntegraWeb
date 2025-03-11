package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import questions.ElementVisible;
import tasks.common.ClickElement;
import ui.DashboardPage;
import ui.VoluntaryContributionsPage;
import ui.WithdrawVoluntaryContributionsPage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class VoluntaryContributionsStepDefinitions {

    @And("el usuario selecciona la opción Abre o deposita a tu cuenta de Aportes Voluntarios")
    public void elusuarioseleccionalaopciónAbreodepositaatucuentadeAportesVoluntarios() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                DashboardPage.MY_PROCEDURES_OPTIONS_BUTTON,
                false,
                "Abre o deposita a tu cuenta de Aportes Voluntarios"));
    }

    @And("el usuario hace clic a Empecemos")
    public void elUsuarioHaceClicAEmpecemos() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.LETS_BEGIN_BUTTON,
                false));
    }

    @And("el usuario selecciona Abrir Una Cuenta {string}")
    public void elUsuarioSeleccionaAbrirUnaCuenta(String tipo_cuenta) {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.SELECT_VOLUNTARYCONTRIBUTIONTYPE_BUTTON,
                false,
                tipo_cuenta));
    }

    @And("el usuario hace clic en Continuar")
    public void elUsuarioHaceClicEnContinuar() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.CONTINUE_BUTTON,
                false
                ));
    }

    @And("el usuario elige el tipo de fondo {string}")
    public void elUsuarioEligeElTipoDeFondo(String tipo_fondo) {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.CHECKBOX_TYPEFUND,
                true,
                tipo_fondo));
    }

    @And("el usuario hace clic en Abrir Cuenta")
    public void elUsuarioHaceClicEnAbrirCuenta() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.BUTTON_OPENACCOUNT,
                true
                ));
    }

    @And("el usuario hace clic en Realizar depósito")
    public void elUsuarioHaceClicEnRealizarDepósito() {
    }

    @Then("el usuario valida que la cuenta se haya creado correctamente")
    public void elUsuarioValidaQueLaCuentaSeHayaCreadoCorrectamente() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                VoluntaryContributionsPage.ACCOUNTCREATED_LABEL), is(true)));
    }

    @And("el usuario elige el deposito {string}")
    public void elUsuarioEligeElDeposito(String tipo_deposito) {
    }
}
