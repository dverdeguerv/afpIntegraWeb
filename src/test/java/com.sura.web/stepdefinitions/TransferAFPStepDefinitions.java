package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.targets.Target;
import questions.ElementVisible;
import tasks.common.*;
import ui.HomePage;
import ui.TransferFormPage;
import ui.TransferPage;


import static org.hamcrest.Matchers.is;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static tasks.common.ScrollTo.element;

import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;
import ui.Withdraw4UITPage;


public class TransferAFPStepDefinitions {

    @When("el usuario hace clic en el botón de Hazte cliente")
    public void elUsuarioHaceClicEnElBotónDeHazteCliente() {
        theActorInTheSpotlight().attemptsTo(WaitForPageToLoad.withTimeout(10));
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
        theActorInTheSpotlight().should(seeThat(
                ElementVisible.isVisible(TransferPage.VALIDAR_SOLICITUD),
                is(true))
        );
    }

    @And("el usuario ingresa {string} en DNI")
    public void elUsuarioIngresaEnDNI(String DNI) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(TransferFormPage.INPUT_DNI,
                DNI.trim()));
    }

    @And("el usuario ingresa {string} en Correo Electrónico")
    public void elUsuarioIngresaEnCorreoElectrónico(String correo) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(TransferFormPage.INPUT_CORREO,
                correo.trim()));
    }

    @And("el usuario ingresa {string} en Confirmar Correo Electrónico")
    public void elUsuarioIngresaEnConfirmarCorreoElectrónico(String correo) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(TransferFormPage.INPUT_CONFIRMAR_CORREO,
                correo.trim()));
    }

    @And("el usuario ingresa {string} en Celular")
    public void elUsuarioIngresaEnCelular(String celular) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(TransferFormPage.INPUT_CELULAR,
                celular.trim()));
    }

    @And("el usuario {string} el check de mejores oportunidades de ahorro e inversión")
    public void elUsuarioElCheckDeMejoresOportunidadesDeAhorroEInversión(String marca) {
        if (marca.trim().equalsIgnoreCase("marca")){
            theActorInTheSpotlight().attemptsTo(ClickElement.on(TransferFormPage.CHECK_INFO,false));
        }
    }

    @And("el usuario sigue el proceso haciendo clic en el botón Continuar")
    public void elUsuarioSigueElProcesoHaciendoClicEnElBotónContinuar() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(TransferFormPage.BUTTON_CONTINUAR, true));
    }

    @Then("el usuario valida el mensaje {string} al realizar un traspaso AFP Integra")
    public void elUsuarioValidaElMensajeAlRealizarUnTraspasoAFPIntegra(String mensaje) {
     //   theActorInTheSpotlight().attemptsTo(WaitFor.seconds(15)); //tiempo explicito
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                TransferFormPage.TEXT_VALIDAR, mensaje), is(true)));
    }

    @When("el usuario hace clic en el botón Hazte cliente en agencia digital")
    public void elUsuarioHaceClicEnElBotónHazteClienteEnAgenciaDigital() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(HomePage.BUTTON_HAZTE_CLIENTE_LOGIN, true)
        );
    }

    @And("el usuario hace clic en continuar")
    public void elUsuarioHaceClicEnContinuar() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(TransferPage.BUTTON_CONTINUAR_1, true)
        );
    }

    @And("el usuario selecciona que {string} vive en la dirección de su DNI")
    public void elUsuarioSeleccionaQueViveEnLaDirecciónDeSuDNI(String valor) throws Exception {
        if (valor.equals("Sí") || valor.equals("No")) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    TransferPage.RADIOBUTTON_TRANSFER,
                    false,
                    valor)
            );
        }else{
            throw new Exception("Solo se aceptan los valores 'Sí' y 'No'");
        }
    }

    @And("el usuario selecciona {string} como AFP actual")
    public void elUsuarioSeleccionaComoAFPActual(String afp) throws Exception {
        if (afp.equals("Prima") || afp.equals("Habitat")|| afp.equals("Profuturo")) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    TransferPage.RADIOBUTTON_TRANSFER,
                    false,
                    afp)
            );
        }else{
            throw new Exception("Solo se aceptan los valores 'Prima', 'Habitat' y 'Profuturo'");
        }
    }

    @And("el usuario selecciona {string} como su Tipo de Fondo")
    public void elUsuarioSeleccionaComoSuTipoDeFondo(String fondo) throws Exception {
        if (fondo.equals("Fondo 1") || fondo.equals("Fondo 2")|| fondo.equals("Fondo 3")) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    TransferPage.RADIOBUTTON_TRANSFER,
                    false,
                    fondo)
            );
        }else{
            throw new Exception("Solo se aceptan los valores 'Fondo 1', 'Fondo 2' y 'Fondo 3'");
        }
    }

    @And("el usuario selecciona {string} como su Tipo de trabajador")
    public void elUsuarioSeleccionaComoSuTipoDeTrabajador(String trabajador) throws Exception {
        if (trabajador.equals("Dependiente (En planilla)") || trabajador.equals("Independiente")) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    TransferPage.RADIOBUTTON_TRANSFER,
                    false,
                    trabajador)
            );
        }else{
            throw new Exception("Solo se aceptan los valores 'Dependiente (En planilla)' y 'Independiente'");
        }
    }

    @And("el usuario hace clic en el Check: Acepto estar informado sobre la rentabilidad y comisiones de AFP Integra")
    public void elUsuarioHaceClicEnElCheckAceptoEstarInformadoSobreLaRentabilidadYComisionesDeAFPIntegra() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(TransferPage.CHECK_ACEPTO_ESTAR_INFORMADO, true)
        );
    }

    @And("el usaurio hace clic en el Check: Realizó alguna actididad economica adicional")
    public void elUsaurioHaceClicEnElCheckRealizóAlgunaActididadEconomicaAdicional() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(TransferPage.CHECK_ACTIVIDAD_ECONOMIA_ADICIONAL, true)
        );
    }

    @And("el usuario ingresa {string} como su actividad económica adicional")
    public void elUsuarioIngresaComoSuActividadEconómicaAdicional(String actividad_economica) {
        theActorInTheSpotlight().attemptsTo(
                EnterText.into(TransferPage.INPUT_ACTIVIDAD_ECONOMICA_ADICIONAL,
                actividad_economica.trim())
        );
    }

    @Then("el usuario valida que está en la página: Firma tu contrato con un selfie")
    public void elUsuarioValidaQueEstáEnLaPáginaFirmaTuContratoConUnSelfie() {
        theActorInTheSpotlight().should(seeThat(
                ElementVisible.isVisible(TransferPage.LABEL_FIRMA_CONTRATO_SELFIE),
                is(true))
        );
    }

    @And("el usaurio hace clic en el Check: Tengo nacionalidad EEUU, Reidente, Ciudadano o +180 Días en EEUU")
    public void elUsaurioHaceClicEnElCheckTengoNacionalidadEEUUReidenteCiudadanoODíasEnEEUU() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(TransferPage.CHECK_TENGO_NACIONALIDAD_ESTADOUNIDENSE, true)
        );
    }

    @And("el usaurio hace clic en el Check: Cargo público nacional o internacional")
    public void elUsaurioHaceClicEnElCheckCargoPúblicoNacionalOInternacional() {
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(TransferPage.CHECK_HE_DESEPENIADO_CARGO_PUBLICO_5_ANIOS, true)
        );
    }

    @And("el usuario ingresa {string} como su Cargo")
    public void elUsuarioIngresaComoSuCargo(String cargo) {
        theActorInTheSpotlight().attemptsTo(
                EnterText.into(TransferPage.INPUT_CARGO_PUBLIC_O_INTER,
                        cargo.trim())
        );
    }

    @And("el usuario ingresa {string} como su Institución")
    public void elUsuarioIngresaComoSuInstitución(String institucion) {
        theActorInTheSpotlight().attemptsTo(
                EnterText.into(TransferPage.INPUT_INSTITUCION_PUBLIC_O_INTER,
                        institucion.trim())
        );
    }
}
