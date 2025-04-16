package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import questions.ElementVisible;
import tasks.common.ClickElement;
import ui.HomePage;
import ui.TransferPage;

import static org.hamcrest.Matchers.is;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;


public class TransferAFPStepDefinitions {

    @When("el usuario hace clic en el botón de Hazte cliente")
    public void elUsuarioHaceClicEnElBotónDeHazteCliente() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(HomePage.BUTTON_HAZTE_CLIENTE, true));
    }


    @And("el usuario hace clic en el botón Cámbiate Ya")
    public void elUsuarioHaceClicEnElBotónCámbiateYa() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(HomePage.BUTTON_CAMBIATE_YA, true));

    }

    @And("el usuario hace clic en el botón Cámbiarme aquí {string}")
    public void elUsuarioHaceClicEnElBotónCámbiarmeAquí(String Posicion) {
        // Obtener el WebDriver asociado al actor
        WebDriver driver = BrowseTheWeb.as(theActorInTheSpotlight()).getDriver();

        // Guardar el identificador de la ventana actual
        String currentWindow = driver.getWindowHandle();

        // Hacer clic en el botón según la posición
        switch (Posicion.toLowerCase()) {
            case "de la cabecera":
                theActorInTheSpotlight().attemptsTo(ClickElement.on(TransferPage.CAMBIARMEAQUI_CABECERA, true));
                break;
            case "del banner":
                theActorInTheSpotlight().attemptsTo(ClickElement.on(TransferPage.CAMBIARMEAQUI_BANNER, true));
                break;
            case "del carrusel vertical":
                theActorInTheSpotlight().attemptsTo(ClickElement.on(TransferPage.CAMBIARMEAQUI_CARRUSEL, true));
                break;
            case "del contenedor azul":
                theActorInTheSpotlight().attemptsTo(ClickElement.on(TransferPage.CAMBIARMEAQUI_CONTENEDOR, true));
                break;
            case "del pie de página":
                theActorInTheSpotlight().attemptsTo(ClickElement.on(TransferPage.CAMBIARMEAQUI_PIE, true));
                break;
            default:
                throw new IllegalArgumentException("No se reconoce el botón: " + Posicion);
        }

        // Cambiar a la nueva ventana y cerrar la anterior
        driver.getWindowHandles()
                .stream()
                .filter(window -> !window.equals(currentWindow)) // Filtrar para obtener la nueva ventana
                .findFirst()
                .ifPresent(newWindow -> {
                    driver.switchTo().window(currentWindow).close(); // Cerrar la ventana actual
                    driver.switchTo().window(newWindow); // Cambiar a la nueva ventana
                });

    }

    @Then("el usuario valida que ingreso al formulario de solicitud de traspaso")
    public void elUsuarioValidaQueIngresoAlFormularioDeSolicitudDeTraspaso() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(TransferPage.VALIDAR_SOLICITUD),is(true)));
    }
}
