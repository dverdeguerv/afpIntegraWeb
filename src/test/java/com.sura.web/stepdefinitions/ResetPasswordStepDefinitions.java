package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import questions.ElementVisible;
import questions.ResetPasswordQuestions;
import tasks.common.*;
import tasks.resetPassword.*;
import ui.*;

import static org.hamcrest.Matchers.is;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;

public class ResetPasswordStepDefinitions {

    @When("el usuario selecciona la opción de ¿Olvidaste tu contraseña?")
    public void elUsuarioSeleccionaLaOpciónDe() {
        theActorInTheSpotlight().attemptsTo(
                WaitForPageToLoad.withTimeout(10),
                ClickElement.on(ResetPasswordPage.BTN_RECOVER_PASSWORD,false)
        );
    }

    @And("el usuario envía el mensaje de verificación al correo electrónico")
    public void elUsuarioHaceClicEnElBotónDeContinuar() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(ResetPasswordPage.NEXT_BUTTON,false)
        );
    }

    @And("el usuario hace click en el boton {string}")
    public void elUsuarioHaceClickEnElBoton(String text) {
        theActorInTheSpotlight().attemptsTo(ButtonSendEmail.withData(text));
    }

    @And("el usuario hace clic en el siguiente botón")
    public void elUsuarioHaceClicEnElSiguienteBotón() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(ResetPasswordPage.NEXT_BUTTON,false)
        );
    }

    @And("el usuario ingresa una nueva contraseña {string}")
    public void elUsuarioIngresaUnaNuevaContraseña(String newPassword) {
        theActorInTheSpotlight().attemptsTo(InputNewPassword.withData(newPassword));
    }

    @Then("el usuario debería ver el mensaje de verificación {string}")
    public void elUsuarioDeberíaVerElMensajeDeVerificación(String messageVerificationEmail) {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                ResetPasswordPage.LABEL_GREAT), is(true))
        );
    }

    @And("el usuario hace clic en el siguiente")
    public void elUsuarioHaceClicEnElSiguiente() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(ResetPasswordPage.CONTINUE_BUTTON,false)
        );
    }

    @Then("el usuario debería ver el mensaje de Superaste el número de intentos")
    public void elUsuarioDeberíaVerElMensajeDeSuperasteElNúmeroDeIntentos() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                ResetPasswordPage.MENSAJE_SUPERASTESINTENTOS), is(true)));
    }

    @Then("el usuario visualiza el mensaje de bloqueo temporal")
    public void elUsuarioVisualizaElMensajeDeBloqueoTemporal() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                ResetPasswordPage.MENSAJE_BLOQUEO), is(true)));
    }

    @And("el usuario hace clic en el botón Cambiar contraseña")
    public void elUsuarioHaceClicEnElBotónCambiarContraseña() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(ResetPasswordPage.BUTTON_CAMBIARCONTRASEÑA,true));
    }

    @And("el usuario cierra el mensaje informativo")
    public void elUsuarioCierraElMensajeInformativo() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(ResetPasswordPage.OK_BUTTON,false));
    }

    @When("el usuario abre la página de inicio de sesión para probar el cambio de contraseña")
    public void elUsuarioAbreLaPáginaDeInicioDeSesiónParaProbarElCambioDeContraseña() {

        String loginurl = EnvironmentSpecificConfiguration.from(SystemEnvironmentVariables.createEnvironmentVariables())
                .getProperty("environments.default.login.url");

        theActorInTheSpotlight().attemptsTo(
                OpenNewTab.now(),
                NavigateToUrl.to(loginurl)
        );
    }

    @When("el usuario hace clic en la opción Crear o recuperar contraseña")
    public void elUsuarioHaceClicEnLaOpciónCrearORecuperarContraseña() {
        // theActorInTheSpotlight().attemptsTo(WaitFor.seconds(3));
        theActorInTheSpotlight().attemptsTo(ClickElementJs.on(HomePage.BUTTON_RECUPERAR_CONTRASENA));

    }

    @And("el usuario hace clic en el botón Cambiar contraseña desde pagina principal")
    public void elUsuarioHaceClicEnElBotónCambiarContraseñaDesdePaginaPrincipal() {
        // theActorInTheSpotlight().attemptsTo(WaitFor.seconds(3));
        theActorInTheSpotlight().attemptsTo(ClickElementJs.on(HomePage.BUTTON_CAMBIAR_CONTRASENA));
    }

    @Then("el usuario deberia ver el mensaje de actualizar tus datos")
    public void elUsuarioDeberiaVerElMensajeDeActualizarTusDatos() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                ResetPasswordPage.MESSAGE_UPDATE_DATA), is(true)));
    }

    @And("el usuario selecciona tipo documento {string} e ingresa número documento {string}")
    public void elUsuarioSeleccionaTipoDocumentoEIngresaNúmeroDocumento(String tipoDoc, String numDoc) {

        theActorInTheSpotlight().attemptsTo(
                WaitForPageToLoad.withTimeout(10),
                WaitFor.seconds(2)
        );

        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(ResetPasswordPage.CBO_TYPE_DOCUMENT,false),
                WaitFor.seconds(1),
                ClickElement.on(ResetPasswordPage.CBO_ITEM_TYPE_DOCUMENT,false,tipoDoc)
        );

        theActorInTheSpotlight().attemptsTo(
                EnterText.into(ResetPasswordPage.TXT_NUM_DOCUMENT,numDoc)
        );
    }

    @Then("el usuario debería ver el mensaje de confirmación de envio de correo para generar tu contraseña")
    public void elUsuarioDeberíaVerElMensajeDeConfirmaciónDeEnvioDeCorreoParaGenerarTuContraseña() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                ResetPasswordPage.MESSAGE_HAPPY_VERIFICATION_EMAIL), is(true))
        );
    }

    @And("el usuario hace click en el link: No es mi correo, mostrar otro metodo")
    public void elUsuarioHavceClickEnElLinkNoEsMiCorreoMostrarOtroMetodo() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(ResetPasswordPage.BUTTON_MOSTRAR_OTRO_METODO,false)
        );
    }


    @And("el usuario hace click en el link: ¿No son tus datos? Actualízalos")
    public void elUsuarioHaceClickEnElLinkNoSonTusDatosActualízalos() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(ResetPasswordPage.BUTTON_NO_SON_TUS_DATOS_ACTUALIZALO,false)
        );
    }
}
