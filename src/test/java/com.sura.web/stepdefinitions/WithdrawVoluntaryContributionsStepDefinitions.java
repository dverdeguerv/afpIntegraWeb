package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.Bank;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import questions.ElementVisible;
import tasks.changeFund.EnterSecurityCodeInFields;
import tasks.common.*;
import tasks.dashboard.MyProceduresOptions;
import tasks.outlook.LoginOutlook;
import tasks.outlook.SearchSecurityCode;
import tasks.resetPassword.SelectFirstEmail;
import tasks.withdrawVoluntaryContributions.ButtonEntendido;
import tasks.withdrawVoluntaryContributions.InputAmountWithdraw;
import tasks.withdrawVoluntaryContributions.SelectWithdrawType;
import ui.LoginOutlookPage;
import ui.OutlookPage;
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
        theActorInTheSpotlight().attemptsTo(WaitFor.seconds(50));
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
    public void elUsuarioIngresaAOutlookConSuCorreoYClave(String correo, String clave) {
       // theActorInTheSpotlight().attemptsTo(LoginOutlook.login(correo,clave));

        String outlookUrl = EnvironmentSpecificConfiguration.from(SystemEnvironmentVariables.createEnvironmentVariables())
                .getProperty("environments.default.outlook.url");

        theActorInTheSpotlight().attemptsTo(
                OpenNewTab.now(),
                NavigateToUrl.to(outlookUrl),
                ClickElement.on(LoginOutlookPage.INP_EMAIL_USER,false),
                EnterText.into(LoginOutlookPage.INP_EMAIL_USER,correo),
                ClickElement.on(LoginOutlookPage.NEXT_BUTTON,false),
                WaitFor.seconds(5),
                ClickElement.on(LoginOutlookPage.INP_PASSWORD_USER,false),
                EnterText.into(LoginOutlookPage.INP_PASSWORD_USER,clave),
                ClickElement.on(LoginOutlookPage.NEXT_BUTTON,false),
                ClickElement.on(LoginOutlookPage.BTN_YES_NOT_OPTION,false, "Sí"),
                WaitForPageToLoad.withTimeout(10),
                ClickElement.on(OutlookPage.ACCOUNT_1, false),
                WaitFor.seconds(5)
               // WaitForPageToLoad.withTimeout(30)
        );
    }

    @And("el usuario obtiene un código de seguridad")
    public void elUsuarioObtieneUnCódigoDeSeguridad() {
        theActorInTheSpotlight().attemptsTo(SearchSecurityCode.on());
//        theActorInTheSpotlight().attemptsTo(
//                WaitFor.seconds(5),
//                ClickElement.on(OutlookPage.TXT_SEARCH,false),
//                EnterText.into(OutlookPage.TXT_SEARCH,asunto),
//                ClickElement.on(OutlookPage.BTN_SEARCH,false),
//                WaitFor.seconds(2),
//                SelectFirstEmail.now()
//        );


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


    @When("el usuario hace la búsqueda de Retirar de tu cuenta de Aportes Voluntarios")
    public void elUsuarioHaceLaBúsquedaDeRetirarDeTuCuentaDeAportesVoluntarios() {
        theActorInTheSpotlight().attemptsTo(WaitFor.seconds(3));
        theActorInTheSpotlight().attemptsTo(ClickElementJs.on(WithdrawVoluntaryContributionsPage.BUSQUEDA_RETIRO_VOLUNTARIO));
    }

    @And("el usuario hace clic en la opción Retirar de tu cuenta de Aportes Voluntarios")
    public void elUsuarioHaceClicEnLaOpciónRetirarDeTuCuentaDeAportesVoluntarios() {
        theActorInTheSpotlight().attemptsTo(WaitFor.seconds(3));
        theActorInTheSpotlight().attemptsTo(ClickElementJs.on(WithdrawVoluntaryContributionsPage.BUTTON_RETIRO_VOLUNTARIO));
    }
}