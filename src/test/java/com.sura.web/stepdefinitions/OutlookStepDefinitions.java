package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import org.openqa.selenium.Keys;
import tasks.common.*;
import tasks.dashboard.CloseModalPresent;
import tasks.outlook.OpenOutlookAndRetrieveCode;
import tasks.outlook.SearchFirstEmail;
import tasks.outlook.SearchSecurityCode;
import tasks.resetPassword.ButtonShowContent;
import tasks.resetPassword.ClickLinkChoose;
import tasks.resetPassword.SelectFirstEmail;
import ui.LoginOutlookPage;
import ui.OutlookPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class OutlookStepDefinitions {

    @And("el usuario cierra va ventana modal informativa")
    public void el_usuario_cierra_va_ventana_modal_informativa() {
       // theActorInTheSpotlight().attemptsTo(WaitFor.seconds(5));
        theActorInTheSpotlight().attemptsTo(CloseModalPresent.close());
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
                ClickElement.on(LoginOutlookPage.BTN_YES_NOT_OPTION,false, "Sí")
              //  WaitForPageToLoad.withTimeout(10),
              //  ClickElement.on(OutlookPage.ACCOUNT_1, false)
             //   WaitForPageToLoad.withTimeout(10)
        );
    }

    @And("el usuario ingresa a su bandeja de entrada Outlook")
    public void elUsuarioIngresaASuBandejadeEntradaOutlook() {
        String email = System.getenv("email_test");
        String password = System.getenv("password_test");
        elUsuarioIngresaAOutlookConElCorreoYClave(email,password);
    }

    @And("el usuario búsca el último correo con el asunto {string}")
    public void elUsuarioBúscaElÚltimoCorreoConElAsunto(String asunto) {
        theActorInTheSpotlight().attemptsTo(
                WaitFor.seconds(15),
                WaitForPageToLoad.withTimeout(10),
                ClickElement.on(OutlookPage.TXT_SEARCH,false)
        );

        theActorInTheSpotlight().attemptsTo(
                WaitFor.seconds(5),
                EnterText.into(OutlookPage.TXT_SEARCH,asunto)
        );

        theActorInTheSpotlight().attemptsTo(
                WaitFor.seconds(5),
                PressKey.on(OutlookPage.TXT_SEARCH, Keys.ENTER)
        );

        theActorInTheSpotlight().attemptsTo(
                WaitFor.seconds(5),
                ClickElement.on(OutlookPage.TAB_MAIL,false)
        );

        theActorInTheSpotlight().attemptsTo(
                WaitFor.seconds(2),
                SearchFirstEmail.now()
                // SelectFirstEmail.now()
        );

    }

    @And("el usuario obtiene un código de seguridad")
    public void elUsuarioObtieneUnCódigoDeSeguridad() {
        theActorInTheSpotlight().attemptsTo(SearchSecurityCode.on());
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

    @And("el usuario ingresa a outlook con su correo: {string} y clave: {string}, búsca el úmtimo correo con el asunto {string} y obtiene el código de seguridad")
    public void elUsuarioIngresaAOutlookConSuCorreoYClaveBúscaElÚmtimoCorreoConElAsuntoYObtieneElCódigoDeSeguridad(String correo, String clave, String asunto) {
        theActorInTheSpotlight().attemptsTo(OpenOutlookAndRetrieveCode.withCredentials(correo, clave, asunto));
    }
}