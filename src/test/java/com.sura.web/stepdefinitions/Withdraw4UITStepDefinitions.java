package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Upload;
import questions.ElementVisible;
import tasks.common.*;
import ui.Withdraw4UITPage;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.SecureRandom;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class Withdraw4UITStepDefinitions {

    @And("el usuario ingresa el monto que desea retirar de {string} soles")
    public void elUsuarioIngresaElMontoQueDeseaRetirarDeSoles(String monto) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_MONTO,
                monto.trim()
        ));
    }

    @And("el usuario selecciona donde quiere enviar su dinero: {string}")
    public void elUsuarioSeleccionaDondeQuiereEnviarSuDinero(String enviar_dinero) throws Exception {
        if ("Enviar todo a un banco".equals(enviar_dinero)) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    Withdraw4UITPage.RADIOBUTTON_4UIT,
                    false,
                    "Enviar todo a un banco"
            ));

        } else if ("A una Cuenta de Aportes Voluntarios".equals(enviar_dinero)) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    Withdraw4UITPage.RADIOBUTTON_4UIT,
                    false,
                    "A una Cuenta de Aportes Voluntarios"
            ));
        } else {
            throw new Exception("Solo acepta valores : 'Enviar todo a un banco' o 'A una Cuenta de Aportes Voluntarios'");
        }
    }

    @And("el usuario hace clic en Continuar para ingresar la info. de su banco")
    public void elUsuarioHaceClicEnContinuarParaIngresarLaInfoDeSuBanco() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.BUTTON_CONTINUAR_1,
                false
        ));
    }

    @And("el usuario selecciona donde quiere recibir su dinero: {string}")
    public void elUsuarioSeleccionaDondeQuiereRecibirSuDinero(String recibir_dinero) throws Exception {
        if ("Entidad financiera en Perú".equals(recibir_dinero)) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    Withdraw4UITPage.RADIOBUTTON_4UIT,
                    false,
                    "Entidad financiera en Perú"
            ));
        } else if ("Entidad financiera en el extranjero".equals(recibir_dinero)) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    Withdraw4UITPage.RADIOBUTTON_4UIT,
                    false,
                    "Entidad financiera en el extranjero"
            ));
        } else {
            throw new Exception("Entidad financiera en Perú' o 'Entidad financiera en el extranjero'");
        }
    }

    @And("el usuario ingresa los datos de su domicilio \\({string}): {string}")
    public void elUsuarioIngresaLosDatosDeSuDomicilio(String tipo_domicilio, String valor) throws InterruptedException {
        String id = "";
        if (tipo_domicilio.equals("Departamento")) {
            id = "dropdown_options_sltDepartment";
        } else if (tipo_domicilio.equals("Provincia")) {
            id = "dropdown_options_sltProvince";
        } else if (tipo_domicilio.equals("Distrito")) {
            id = "dropdown_options_sltDistrict";
        } else {
            throw new IllegalArgumentException("Error: tipo de domicilio " + tipo_domicilio + " inválido.");
        }

        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.DESPLEGABLE_4UIT,
                false,
                tipo_domicilio
        ));
        Thread.sleep(500);
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.ITEM_DESPLEGABLE_4UIT,
                false,
                id,
                valor
        ));
    }

    @And("el usuario ingresa su dirección: {string}")
    public void elUsuarioIngresaSuDirección(String direccion) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_DIRECCION,
                direccion.trim()
        ));
    }

    @And("el usuario selecciona {string} para ingresar datos de su banco")
    public void elUsuarioSeleccionaParaIngresarDatosDeSuBanco(String mi_cuenta) {
        if ("Depósito en mi cuenta".equals(mi_cuenta)) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    Withdraw4UITPage.RADIOBUTTON_4UIT,
                    false,
                    "Depósito en mi cuenta"
            ));
        } else if ("No tengo cuenta".equals(mi_cuenta)) {

            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    Withdraw4UITPage.RADIOBUTTON_4UIT,
                    false,
                    "No tengo cuenta"
            ));
        }
    }

    @And("el usuario selecciona su banco: {string} y su nro. cta. soles: {string}")
    public void elUsuarioSeleccionaSuBancoYSuNroCtaSoles(String nombre_banco, String nro_cta) {
        if ("aleatorio".equals(nro_cta)) {
            SecureRandom random = new SecureRandom();
            StringBuilder numero = new StringBuilder();
            for (int i = 0; i < 10; i++) {
                numero.append(random.nextInt(10)); // genera dígito entre 0 y 9
            }
            nro_cta = String.valueOf(numero);
        }
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.DESPLEGABLE_BANCO,
                false
        ));
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.ITEM_DESPLEGABLE_4UIT,
                false,
                "dropdown_options_sltBank",
                nombre_banco
        ));
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_NRO_CTA,
                nro_cta.trim()
        ));
    }

    @And("el usuario hace clic en Continuar para ver el detalle")
    public void elUsuarioHaceClicEnContinuarParaVerElDetalle() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.BUTTON_CONTINUAR_2,
                false
        ));
    }

    @When("el usuario hace click en Registrar mi solicitud")
    public void elUsuarioHaceClickEnRegistrarMiSolicitud() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.BUTTON_REGISTRAR_SOLICITUD,
                false
        ));
    }

    @Then("el usuario valida que su solicitud se ha registrado con éxito")
    public void elUsuarioValidaQueSuSolicitudSeHaRegistradoConÉxito() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                Withdraw4UITPage.LABEL_SOLICITUD_REGISTRADA_EXITO), is(true))
        );
    }

    @And("el usuario selecciona como su pais de residencia: {string}")
    public void elUsuarioSeleccionaComoSuPaisDeResidencia(String pais) throws InterruptedException {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.DESPLEGABLE_4UIT,
                false,
                "País de residencia"
        ));
        Thread.sleep(500);
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.ITEM_DESPLEGABLE_4UIT,
                false,
                "dropdown_options_sltCountryResidence",
                pais
        ));
    }

    @And("el usuario ingresa su ciudad de residencia: {string}")
    public void elUsuarioIngresaSuCiudadDeResidencia(String ciudad) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_CIUDAD_RESIDENCIA,
                ciudad.trim()
        ));
    }

    @And("el usuario ingresa su dirección de residencia: {string}")
    public void elUsuarioIngresaSuDirecciónDeResidencia(String direccion) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_DIRECCION_RESIDENCIA,
                direccion.trim()
        ));
    }

    @And("el usuario ingresa los datos bancario de su país \\(Banco destino): {string}")
    public void elUsuarioIngresaLosDatosBancarioDeSuPaísBancoDestino(String banco_destino) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_BANCO_DESTINO,
                banco_destino.trim()
        ));
    }

    @And("el usuario ingresa los datos bancario de su país \\(Ciudad de banco destino): {string}")
    public void elUsuarioIngresaLosDatosBancarioDeSuPaísCiudadDeBancoDestino(String ciudad_banco) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_CIUDAD_BANCO,
                ciudad_banco.trim()
        ));
    }

    @And("el usuario ingresa los datos bancario de su país \\(Nombres registrados en el banco): {string}")
    public void elUsuarioIngresaLosDatosBancarioDeSuPaísNombresRegistradosEnElBanco(String nombre_banco_destino) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_NOMBRE_BANCO,
                nombre_banco_destino.trim()
        ));
    }

    @And("el usuario ingresa los datos bancario de su país \\(Apellidos registrados en el banco): {string}")
    public void elUsuarioIngresaLosDatosBancarioDeSuPaísApellidosRegistradosEnElBanco(String apellido_banco_destino) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_APELLIDOS_BANCO,
                apellido_banco_destino.trim()
        ));
    }

    @And("el usuario selecciona los datos de su cuenta \\(Moneda para transferencia): {string}")
    public void elUsuarioIngresaLosDatosDeSuCuentaMonedaParaTransferencia(String moneda) throws InterruptedException {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.DESPLEGABLE_4UIT,
                false,
                "Moneda para transferencia"
        ));
        Thread.sleep(500);
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.ITEM_DESPLEGABLE_4UIT,
                false,
                "dropdown_options_sltCurrencyDestinationBank",
                moneda
        ));
    }

    @And("el usuario selecciona los datos de su cuenta \\(Tipo de cuenta): {string}")
    public void elUsuarioIngresaLosDatosDeSuCuentaTipoDeCuenta(String tipo_cuenta) throws InterruptedException {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.DESPLEGABLE_4UIT,
                false,
                "Tipo de cuenta"
        ));
        Thread.sleep(500);
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.ITEM_DESPLEGABLE_4UIT,
                false,
                "dropdown_options_sltTypeAccountDestination",
                tipo_cuenta
        ));
    }

    @And("el usuario ingresa su número de cuenta estino: {string}")
    public void elUsuarioIngresaSuNúmeroDeCuentaEstino(String nro_cuenta_destino) {
        if ("aleatorio".equals(nro_cuenta_destino)) {
            SecureRandom random = new SecureRandom();
            StringBuilder numero = new StringBuilder();
            for (int i = 0; i < 10; i++) {
                numero.append(random.nextInt(10)); // genera dígito entre 0 y 9
            }
            nro_cuenta_destino = String.valueOf(numero);
        }

        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_NRO_CUENTA_DESTINO,
                nro_cuenta_destino.trim()
        ));
    }

    @And("el usuario selecciona los datos de su cta. \\(Tipo SWIFT o BIC): {string} con el núm: {string}")
    public void elUsuarioSeleccionaLosDatosDeSuCuentaTipoSWIFTOBICConElNúmero(String SWIFT_O_BIC, String NUM_SWIFT_O_BIC) throws InterruptedException {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.DESPLEGABLE_4UIT,
                false,
                "Tipo SWIFT o BIC"
        ));
        Thread.sleep(500);
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.ITEM_DESPLEGABLE_4UIT,
                false,
                "dropdown_options_sltTypeOption1",
                SWIFT_O_BIC
        ));
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_NRO_SWIFT_BIC,
                NUM_SWIFT_O_BIC.trim()
        ));
    }

    @And("el usuario selecciona los datos de su cta. \\(Tipo ABA o IBAN): {string} con el núm: {string}")
    public void elUsuarioSeleccionaLosDatosDeSuCtaTipoABAOIBANConElNúm(String Tipo_ABA_o_IBAN, String num_Tipo_ABA_o_IBAN) throws InterruptedException {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.DESPLEGABLE_4UIT,
                false,
                "Tipo ABA o IBAN"
        ));
        Thread.sleep(500);
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.ITEM_DESPLEGABLE_4UIT,
                false,
                "dropdown_options_sltTypeOption2",
                Tipo_ABA_o_IBAN
        ));
        if (!Tipo_ABA_o_IBAN.equalsIgnoreCase("No aplica")) {

            theActorInTheSpotlight().attemptsTo(EnterText.into(
                    Withdraw4UITPage.TEXTBOX_num_Tipo_ABA_o_IBAN,
                    num_Tipo_ABA_o_IBAN.trim()
            ));
        }
    }

    @And("el usuario selecciona los datos de su cta. \\(Tipo CLABE o Transit Number): {string} con el núm: {string}")
    public void elUsuarioSeleccionaLosDatosDeSuCtaTipoCLABEOTransitNumberConElNúm(String Tipo_CLABE_o_Transit_Number, String num_Tipo_CLABE_o_Transit_Number) throws InterruptedException {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.DESPLEGABLE_4UIT,
                false,
                "Tipo CLABE o Transit Number"
        ));
        Thread.sleep(500);
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.ITEM_DESPLEGABLE_4UIT,
                false,
                "dropdown_options_sltTypeOption3",
                Tipo_CLABE_o_Transit_Number
        ));
        if (!Tipo_CLABE_o_Transit_Number.equalsIgnoreCase("No aplica")) {
            theActorInTheSpotlight().attemptsTo(EnterText.into(
                    Withdraw4UITPage.TEXTBOX_Tipo_CLABE_o_Transit_Number,
                    num_Tipo_CLABE_o_Transit_Number.trim()
            ));
        }
    }

    @And("el usuario sube una imagen con sus datos bancarios")
    public void elUsuarioSubeUnaImagenConSusDatosBancarios() throws Exception {

        Path rutaImagen = archivoTemporalDesdeClasspath("images/imagen.png");

        theActorInTheSpotlight().attemptsTo(
                new EnableRemoteFileDetector(),
                Upload.theFile(rutaImagen).to(Withdraw4UITPage.INPUT_SUBIR_IMAGEN)
        );

    }

    private Path archivoTemporalDesdeClasspath(String resourcePath) throws Exception {
        // resourcePath: ej. "images/mi-foto.png" (sin slash inicial)
        try (InputStream in = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalArgumentException("Recurso no encontrado en classpath: " + resourcePath);
            }
            String suffix = resourcePath.contains(".") ? resourcePath.substring(resourcePath.lastIndexOf('.')) : ".tmp";
            Path temp = Files.createTempFile("upload-", suffix);
            Files.copy(in, temp, StandardCopyOption.REPLACE_EXISTING);
            temp.toFile().deleteOnExit();
            return temp;
        }
    }

    @And("el usuario selecciona {string} tiene un banco intermediario")
    public void elUsuarioSeleccionaTieneUnBancoIntermediario(String intermediario) throws Exception {
        if ("Si".equalsIgnoreCase(intermediario)) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    Withdraw4UITPage.RADIOBUTTON_4UIT,
                    false,
                    "Sí tengo un banco intermediario"
            ));

        } else if ("No".equalsIgnoreCase(intermediario)) {
            theActorInTheSpotlight().attemptsTo(ClickElement.on(
                    Withdraw4UITPage.RADIOBUTTON_4UIT,
                    false,
                    "No tengo un banco intermediario"
            ));
        } else {
            throw new Exception("Tiene un banco intermediario solo acepta 'Si' o 'No'");
        }
    }

    @And("el usuario ingresa el monto que desea trasladar a APV: {string}")
    public void elUsuarioIngresaElMontoQueDeseaTrasladarAAPV(String monto) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                Withdraw4UITPage.TEXTBOX_MONTO_APV,
                monto.trim()
        ));
    }

    @And("el usuario hace clic en Continuar para revisar sus datos")
    public void elUsuarioHaceClicEnContinuarParaRevisarSusDatos() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.BUTTON_CONTINUAR_1,
                false
        ));
    }

    @Then("el usuario valida el mensaje que necesita una cuenta")
    public void elUsuarioValidaElMensajeQueNecesitaUnaCuenta() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                Withdraw4UITPage.LABEL_NECESITA_UNA_CUENTA), is(true))
        );
    }

    @And("el usuario duplica la pestaña actual")
    public void elUsuarioDuplicaLaPestañaActual() throws InterruptedException {
        Thread.sleep(5000);
        theActorInTheSpotlight().attemptsTo(WaitForPageToLoad.withTimeout(30));
        theActorInTheSpotlight().attemptsTo(DuplicateTab.now());
    }

    @And("el usuario se dirige a la pestaña duplicada")
    public void elUsuarioSeDirigeALaPestañaDuplicada() {
        theActorInTheSpotlight().attemptsTo(SwitchToLastTab.now());
    }

    @And("el usuario selecciona su tipo de fondo si no tiene: {string}")
    public void elUsuarioSeleccionaSuTipoDeFondoSiNoTiene(String tipo_fondo) throws Exception {
        if (!tipo_fondo.isEmpty()) {
            if (tipo_fondo.equals("Fondo 1") || tipo_fondo.equals("Fondo 2") || tipo_fondo.equals("Fondo 3")) {
                theActorInTheSpotlight().attemptsTo(ClickElement.on(
                        Withdraw4UITPage.DESPLEGABLE_TIPO_FONDO,
                        false
                ));
                theActorInTheSpotlight().attemptsTo(ClickElement.on(
                        Withdraw4UITPage.ITEM_DESPLEGABLE_4UIT,
                        false,
                        "dropdown_options_sltFundApv",
                        tipo_fondo
                ));
            } else {
                throw new Exception("Solo acepta valores : 'Fondo 1', 'Fondo 2' y 'Fondo 3'");
            }
        }
    }

    @When("el usuario hace clic en ¿Cómo va mi solicitud de retiro?")
    public void elUsuarioHaceClicEnCómoVaMiSolicitudDeRetiro() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                Withdraw4UITPage.BUTTON_COMO_VA_MI_SOLICITUD,
                false
        ));
    }

    @Then("el usuario visualiza su estado de solicitud: {string}")
    public void elUsuarioVisualizaSuEstadoDeSolicitud(String estado) {
        theActorInTheSpotlight().should(seeThat(
                ElementVisible.isVisible(
                        Withdraw4UITPage.LABEL_ESTADO_SOLICITUD,
                        estado)
                )
        );
    }
}
