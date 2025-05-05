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
import ui.LoginOutlookPage;
import ui.OutlookPage;
import ui.ResetPasswordPage;
import ui.WithdrawVoluntaryContributionsPage;

import static org.hamcrest.Matchers.is;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;

public class ResetPasswordStepDefinitions {

    @When("el usuario selecciona la opción de ¿Olvidaste tu contraseña?")
    public void elUsuarioSeleccionaLaOpciónDe() {
        theActorInTheSpotlight().attemptsTo(new ButtonResetPassword());
    }

    @And("el usuario envía el mensaje de verificación al correo electrónico")
    public void elUsuarioHaceClicEnElBotónDeContinuar() {
        theActorInTheSpotlight().attemptsTo(new ButtonNext());
    }

    @And("el usuario hace click en el boton {string}")
    public void elUsuarioHaceClickEnElBoton(String text) {
        theActorInTheSpotlight().attemptsTo(ButtonSendEmail.withData(text));
    }

    @Then("el usuario debería ver el mensaje de confirmación {string}")
    public void elUsuarioDeberíaVerElMensajeDeConfirmación(String message) {
        theActorInTheSpotlight().should(seeThat(ResetPasswordQuestions.ValidateMessageConfirmation(), containsString(message.trim())));
    }

    @When("el usuario abre el enlace en su correo")
    public void elUsuarioAbreElEnlaceEnSuCorreo() {
        theActorInTheSpotlight().wasAbleTo(OpenUrlOutlook.loginOutlook());
    }

    @And("el usuario ingresa el usuario {string} del correo")
    public void elUsuarioIngresaElUsuarioDelCorreo(String userEmail) {
        theActorInTheSpotlight().attemptsTo(InputUserEmail.withData(userEmail));
    }

    @And("el usuario hace clic en el siguiente botón")
    public void elUsuarioHaceClicEnElSiguienteBotón() {
        theActorInTheSpotlight().attemptsTo(new ButtonNext());
    }

    @And("el usuario ingresa la contraseña {string} del correo")
    public void elUsuarioIngresaLaContraseñaDelCorreo(String passwordEmail) {
        theActorInTheSpotlight().attemptsTo(InputPasswordEmail.withData(passwordEmail));
    }

    @And("el usuario {string} desea recordar la sesión")
    public void elUsuarioDeseaRecordarLaSesión(String opcion) {
        theActorInTheSpotlight().attemptsTo(ButtonYesNotSession.withData(opcion));
    }

    @And("el usuario busca el correo {string}")
    public void elUsuarioBuscaElCorreo(String titleEmail) {
        theActorInTheSpotlight().attemptsTo(InputSearchEmail.withData(titleEmail));
       // theActorInTheSpotlight().attemptsTo(new ButtonSearch());
        theActorInTheSpotlight().attemptsTo(new SelectFirstEmail());
        theActorInTheSpotlight().attemptsTo(ButtonShowContent.now());
        theActorInTheSpotlight().attemptsTo(ClickLinkChoose.now());
        theActorInTheSpotlight().attemptsTo(SwitchToTab.to(2));
        theActorInTheSpotlight().attemptsTo(new ButtonOk());
    }

    @And("el usuario ingresa una nueva contraseña {string}")
    public void elUsuarioIngresaUnaNuevaContraseña(String newPassword) {
        theActorInTheSpotlight().attemptsTo(InputNewPassword.withData(newPassword));
    }

    @Then("el usuario debería ver el mensaje de verificación {string}")
    public void elUsuarioDeberíaVerElMensajeDeVerificación(String messageVerificationEmail) {

        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                ResetPasswordPage.LABEL_GREAT), is(true)));

        // Get the message
      //  String message = ResetPasswordQuestions.ValidateMessageConfirmationEmail().answeredBy(theActorInTheSpotlight());

        // Print the message to the console
    //    System.out.println("Confirmation Email Message: " + message);

        // Store the message in a variable
     //   String confirmationMessage = message;
     //   theActorInTheSpotlight().should(seeThat(ResetPasswordQuestions.ValidateMessageConfirmationEmail(), containsString(messageVerificationEmail)));
    //    theActorInTheSpotlight().attemptsTo(new ButtonUnderStood());
    }

    @And("el usuario hace clic en el siguiente")
    public void elUsuarioHaceClicEnElSiguiente() {
        theActorInTheSpotlight().attemptsTo(new ButtonContinue());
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

    @And("el usuario ingresa a outlook con el correo {string} y clave {string}")
    public void elUsuarioIngresaAOutlookConElCorreoYClave(String correo, String clave) {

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
                WaitForPageToLoad.withTimeout(10)
        );
    }

    @And("el usuario búsca el último correo con el asunto {string}")
    public void elUsuarioBúscaElÚltimoCorreoConElAsunto(String asunto) {
        theActorInTheSpotlight().attemptsTo(
                WaitFor.seconds(15),
                ClickElement.on(OutlookPage.TXT_SEARCH,false),
                EnterText.into(OutlookPage.TXT_SEARCH,asunto),
                ClickElement.on(OutlookPage.BTN_SEARCH,false),
                WaitFor.seconds(2),
                SelectFirstEmail.now()
        );
    }

    @And("el usuario hace click al enlace de Generación de contraseña")
    public void elUsuarioHaceClickAlEnlaceDeGeneraciónDeContraseña() {

        theActorInTheSpotlight().attemptsTo(
                ButtonShowContent.now(),
                ClickLinkChoose.now(),
                WaitFor.seconds(5),
                SwitchToTab.to(2)
        );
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
}
