package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.questions.Text;
import questions.ElementContainsText;
import questions.ElementVisible;
import questions.LoginQuestions;
import tasks.common.ClickElement;
import tasks.common.EnterText;
import tasks.login.*;
import ui.LoginPage;
import ui.WithdrawVoluntaryContributionsPage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

public class LoginStepDefinitions {

    @Given("que el usuario está en la página de inicio de sesión")
    public void queElUsuarioEstáEnLaPáginaDeInicioDeSesión() {
        theActorCalled("user").wasAbleTo(OpenUrl.loginAFP());
    }

    @And("el usuario selecciona el tipo de documento {string}")
    public void elUsuarioSeleccionaElTipoDeDocumento(String typeDocument) throws InterruptedException {

        Thread.sleep(10000);


        theActorInTheSpotlight().attemptsTo(
                // Ejecuta un refresh usando el WebDriver del actor
                Task.where("{0} refresca la página",
                        a -> BrowseTheWeb.as(a).getDriver().navigate().refresh()
                )
        );


        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(LoginPage.DOCUMENT_TYPE_DROPDOWN, false),
                ClickElement.on(LoginPage.CLICK_OPTION_TYPE_DROPDOWN, false, typeDocument)
        );
    }

    @And("el usuario ingresa el nombre de usuario {string}")
    public void elUsuarioIngresaElNombreDeUsuario(String user) {
        theActorInTheSpotlight().attemptsTo(InputUser.withData(user));
    }

    @And("el usuario ingresa la contraseña {string}")
    public void elUsuarioIngresaLaContraseña(String password) {
        theActorInTheSpotlight().attemptsTo(InputPassword.withData(password));
    }

    @And("el usuario hace clic en el botón de inicio de sesión")
    public void elUsuarioHaceClicEnElBotónDeInicioDeSesión() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(LoginPage.LOGIN_BUTTON, false)
        );
    }

    @Then("el usuario debería ver el mensaje de error {string}")
    public void elUsuarioDeberíaVerElMensajeDeError(String message) {
        theActorInTheSpotlight().should(seeThat(LoginQuestions.ValidateMessage(), equalTo(message)));
    }

    @Then("el usuario debería ver el mensaje de campo user incompleto {string}")
    public void elUsuarioDeberíaVerElMensajeDeCampoUserInvalido(String message) {
        theActorInTheSpotlight().should(seeThat(LoginQuestions.ValidateMessageFieldUser(), containsString(message)));
    }

    @Then("el usuario debería ver el mensaje de campo user inválido {string}")
    public void elUsuarioDeberíaVerElMensajeDeCampoUserInválido(String message) {
        theActorInTheSpotlight().should(seeThat(LoginQuestions.ValidateMessageModalUser(), equalTo(message)));
    }

    @Then("el usuario debería ver el mensaje de campo password incompleta {string}")
    public void elUsuarioDeberíaVerElMensajeDeCampoPasswordIncompleta(String message) {
        theActorInTheSpotlight().should(seeThat(LoginQuestions.ValidateMessageFieldPassword(), equalTo(message)));
    }

    @Then("el usuario valida el mensaje de bienvenida")
    public void elUsuarioValidaElMensajeDeBienvenida() {
        theActorInTheSpotlight().should(
                seeThat(
                        "El mensaje de bienvenida es correcto",
                        LoginQuestions.ValidateMessage(),
                        anyOf(
                                containsString("Bienvenido a tu Agencia Digital"),
                                containsString("Bienvenida a tu Agencia Digital")
                        )
                )
        );
    }

    @Then("el usuario debe ver mensaje de contraseña inválida")
    public void elUsuarioDebeVerMensajeDeContraseñaInválida() {
        theActorInTheSpotlight().should(
                seeThat(
                        "El mensaje de bienvenida es correcto",
                        LoginQuestions.ValidateMessagedos(),
                        anyOf(
                                containsString("Tienes un (1) intento más para ingresar tu contraseña."),
                                containsString("Tienes dos (2) intentos más para ingresar tu contraseña.")
                        )
                )
        );
    }

    @Then("el usuario debería ver el mensaje de datos incorrectos o no es cliente de AFP Integra")
    public void elUsuarioDeberíaVerElMensajeDeDatosIncorrectosONoEsClienteDeAFPIntegra() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                LoginPage.VALIDAR_MENSAJE_DATOSINCORRECT), is(true))
        );
    }

    @And("el usuario ingresa el número de documento {string} y contraseña {string}")
    public void elUsuarioIngresaElNúmeroDeDocumentoYLaContraseña(String num_doc, String pass) {
        theActorInTheSpotlight().attemptsTo(
                EnterText.into(LoginPage.USERNAME_FIELD, num_doc.trim()),
                EnterText.into(LoginPage.PASSWORD_FIELD, pass.trim())
        );
    }

    @Then("el usuario debería ver el mensaje de usuario inválido")
    public void elUsuarioDeberíaVerElMensajeDeUsuarioInválido() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                LoginPage.VALIDAR_MENSAJE_USER_INVALIDO), is(true))
        );
    }
}