package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.conditions.Check;
import questions.ChangeFundQuestions;
import tasks.changeFund.*;
import tasks.common.ClickElement;
import tasks.common.ClickElementJs;
import tasks.common.WaitFor;
import tasks.login.PrincipalUrl;
import tasks.outlook.OpenOutlookAndRetrieveCode;
import ui.ChangeFundPage;
import ui.CookiesPage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;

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
        theActorInTheSpotlight().attemptsTo(SelectTypeFundAndFund.withData(fund_type, fund));
    }

    @And("el usuario hace clic en el botón Continuar")
    public void elUsuarioHafeClicEnElBotónContinuar() {
        theActorInTheSpotlight().attemptsTo(new ButtonContinue());
    }

    @Then("el usuario debería ver {string} en la página")
    public void elUsuarioDeberíaVerEnLaPágina(String text) {
        theActorInTheSpotlight().should(seeThat(ChangeFundQuestions.ValidateMessage(text), containsString(text)));
    }

    @And("el usuario acepta los términos y condiciones")
    public void elUsuarioAceptaLosTérminosYCondiciones() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(ChangeFundPage.ACCEPT_TERMS_CHECKBOX, true));
    }

    @And("el usuario ingresa el código de seguridad obtenido")
    public void elUsuarioIngresaElCódigoDeSeguridadObtenido() {
        String securityCode = theActorInTheSpotlight().recall("securityCode");
        theActorInTheSpotlight().attemptsTo(EnterSecurityCodeInFields.with(securityCode));
    }

    @And("el usuario hace clic en el botón Continuar para enviar código de seguridad")
    public void elUsuarioHaceClicEnElBotónContinuarParaEnviarCódigoDeSeguridad() {
        theActorInTheSpotlight().attemptsTo(new ButtonContinueToCode());
    }

    @And("el usuario hacel clic en Validar código")
    public void elUsuarioHacelClicEnValidarCódigo() {
        theActorInTheSpotlight().attemptsTo(new ButtonValidateCode());
    }

    @And("el usuario ingresa a outlook con su correo: {string} y clave: {string}, búsca el úmtimo correo con el asunto {string} y obtiene el código de seguridad")
    public void elUsuarioIngresaAOutlookConSuCorreoYClaveBúscaElÚmtimoCorreoConElAsuntoYObtieneElCódigoDeSeguridad(String correo, String clave, String asunto) {
        theActorInTheSpotlight().attemptsTo(OpenOutlookAndRetrieveCode.withCredentials(correo, clave, asunto));
    }

    @Then("el usuario valida el mensaje {string}")
    public void elUsuarioValidaElMensaje(String expectedMessage) {
        theActorInTheSpotlight().should(
                seeThat(ChangeFundQuestions.ValidateMessageChangeFund(expectedMessage), containsString(expectedMessage)));
    }

    @Given("que el usuario está en la página principal")
    public void queElUsuarioEstáEnLaPáginaPrincipal() {
        theActorCalled("user").wasAbleTo(PrincipalUrl.CambioAFP());
    }

    @And("el usuario acepta el cookis")
    public void elUsuarioAceptaElCookis() {
        theActorInTheSpotlight().attemptsTo(WaitFor.seconds(10));
        theActorInTheSpotlight().attemptsTo(Check.whether(CookiesPage.COOKIES_ACCEPT.resolveFor(
                theActorInTheSpotlight()).isVisible()).andIfSo(ClickElement.on(CookiesPage.COOKIES_ACCEPT, true)));
    }

    @And("el usuario hace clic en la opción Cambiar tu Tipo de Fondo")
    public void elUsuarioHaceClicEnLaOpciónCambiarTuTipoDeFondo() {
        theActorInTheSpotlight().attemptsTo(WaitFor.seconds(3));
        theActorInTheSpotlight().attemptsTo(ClickElementJs.on(ChangeFundPage.BUTTON_CAMBIAR_FONDO));
    }

    @And("el usuario hace clic en el botón iniciar trámite")
    public void elUsuarioHaceClicEnElBotónIniciarTrámite() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(ChangeFundPage.BUTTON_INICIAR_TRAMITE, true));

    }
}