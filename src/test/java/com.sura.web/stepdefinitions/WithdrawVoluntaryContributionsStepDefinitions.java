package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.Bank;
import questions.ElementVisible;
import tasks.changeFund.EnterSecurityCodeInFields;
import tasks.common.ClickElement;
import tasks.common.EnterText;
import tasks.dashboard.MyProceduresOptions;
import tasks.outlook.LoginOutlook;
import tasks.outlook.SearchSecurityCode;
import tasks.withdrawVoluntaryContributions.ButtonEntendido;
import tasks.withdrawVoluntaryContributions.InputAmountWithdraw;
import tasks.withdrawVoluntaryContributions.SelectWithdrawType;
import ui.WithdrawVoluntaryContributionsPage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class WithdrawVoluntaryContributionsStepDefinitions {

    @And("el usuario selecciona la opción Retira tus Aportes Voluntarios")
    public void elUsuarioDeseaRecordarLaSesión() {
        theActorInTheSpotlight().attemptsTo(MyProceduresOptions.click("Retira tus Aportes "));
    }

    @And("el usuario selecciona el tipo de retiro {string}")
    public void elUsuarioSeleccionaElTipoDeRetiro(String tipo_retiro) {
        theActorInTheSpotlight().attemptsTo(SelectWithdrawType.click(tipo_retiro));
    }

    @And("el usuario ingresa el monto de {string} soles")
    public void elUsuarioIngresaElMontoDeSoles(String amount) {
        theActorInTheSpotlight().attemptsTo(InputAmountWithdraw.withAmount(amount));
    }

    @And("el usuario selecciona el banco {string} donde recibirá su dinero")
    public void elUsuarioSeleccionaElBancoDondeRecibiráSuDinero(String bank) {
        bank = Bank.fromString(bank).getCode();
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                WithdrawVoluntaryContributionsPage.CHECKBOX_BANK,
                true,
                bank));
    }

    @And("el usuario selecciona el tipo de cuenta {string}")
    public void elUsuarioSeleccionaElTipoDeCuenta(String tipo_cuenta) {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(WithdrawVoluntaryContributionsPage.LABEL_TYPEACCOUNT,true));
        theActorInTheSpotlight().attemptsTo(ClickElement.on(WithdrawVoluntaryContributionsPage.SELECT_TYPEACCOUNT, true,
                tipo_cuenta));
    }

    @And("el usuario ingresa {string} en número de cuenta")
    public void elUsuarioIngresaEnNúmeroDeCuenta(String numero_cuenta) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(WithdrawVoluntaryContributionsPage.INPUT_ACCOUNTNUMBER,
                numero_cuenta.trim()));
    }

    @And("el usuario ingresa {string} en CCI")
    public void elUsuarioIngresaEnCCI(String cci) {
        if (cci != null && !cci.trim().isEmpty()) {
            theActorInTheSpotlight().attemptsTo(EnterText.into(WithdrawVoluntaryContributionsPage.INPUT_CCINUMBER,
                    cci.trim()));
        }
    }

    @Then("el usuario valida el resumen de la solicitud")
    public void elUsuarioValidaElResumenDeLaSolicitud() {
    }

    @And("el usuario acepta los términos y condiciones del retiro")
    public void elUsuarioAceptaLosTérminosYCondicionesDelRetiro() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(WithdrawVoluntaryContributionsPage.CHECK_TERMS_AND_CONDITIONS, true));
    }

    @And("el usuario hace clic en el botón Continar retiro")
    public void elUsuarioHaceClicEnElBotónContinarRetiro() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(WithdrawVoluntaryContributionsPage.BUTTON_CONTINUAR, true));
    }

    @And("el usuario hace clic en el botón Continuar para enviar código de seguridad del retiro")
    public void elUsuarioHaceClicEnElBotónContinuarParaEnviarCódigoDeSeguridadDelRetiro() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(WithdrawVoluntaryContributionsPage.BUTTON_CONTINUAR_2, true));
    }

    @And("el usuario ingresa a outlook con su correo: {string} y clave: {string}")
    public void elUsuarioIngresaAOutlookConSuCorreoYClave(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(LoginOutlook.login(usuario,clave));
    }

    @And("el usuario búsca el último correo con el asunto {string} y obtiene el código de seguridad")
    public void elUsuarioBúscaElÚltimoCorreoConElAsuntoYObtieneElCódigoDeSeguridad(String asunto) {
        theActorInTheSpotlight().attemptsTo(SearchSecurityCode.With(asunto));
    }

    @When("el usuario hace clic en Confirmar Retiro")
    public void elUsuarioHaceClicEnConfirmarRetiro() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(WithdrawVoluntaryContributionsPage.CONFIRM_WITHDRAW_BUTTON, true));
    }

    @Then("el usuario valida mensaje de retiro de aportes voluntario exitoso")
    public void elUsuarioValidaMensajeDeRetiroDeAportesVoluntarioExitoso() {
    }

    @Then("el usuario visualizará el mensaje {string}")
    public void elUsuarioVisualizaráElMensaje(String mensaje) {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                WithdrawVoluntaryContributionsPage.LABEL_ERROR_MESSAGE, mensaje), is(true)));
    }

    @And("el usuario ingresa un código de seguridad {string}")
    public void elUsuarioIngresaUnCódigoDeSeguridad(String codigo) {
        theActorInTheSpotlight().attemptsTo(EnterSecurityCodeInFields.with(codigo));
    }

    @Then("el usuario visualiza el mensaje de error: {string}")
    public void elUsuarioVisualizaElMensajeDeError(String mensaje) {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                WithdrawVoluntaryContributionsPage.LABEL_SECURITYCODE_ERROR_MESSAGE, mensaje), is(true)));
    }

    @And("el usuario hace clic en el boton Entendido")
    public void elUsuarioHaceClicEnElBotonEntendido() {
        theActorInTheSpotlight().attemptsTo(new ButtonEntendido());
    }

    @Then("el usuario visualizará el mensaje informativo {string}")
    public void elUsuarioVisualizaráElMensajeInformativo(String mensajeRetiro) {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                WithdrawVoluntaryContributionsPage.LABEL_MESSAGE_SALDOMINIMO, mensajeRetiro), is(true)));
    }


}