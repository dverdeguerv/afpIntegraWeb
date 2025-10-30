package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.security.SecureRandom;

public class Withdraw4UITStepDefinitions {

    @And("el usuario ingresa el monto que desea retirar de {string} soles")
    public void elUsuarioIngresaElMontoQueDeseaRetirarDeSoles(String monto) {


    }



    @And("el usuario selecciona donde quiere enviar su dinero: {string}")
    public void elUsuarioSeleccionaDondeQuiereEnviarSuDinero(String enviar_dinero) {

        if ("Enviar todo a un banco".equals(enviar_dinero)) {



        } else if ("A una Cuenta de Aportes Voluntarios".equals(enviar_dinero)) {



        }

    }

    @And("el usuario hace clic en Continuar para ingresar la info. de su banco")
    public void elUsuarioHaceClicEnContinuarParaIngresarLaInfoDeSuBanco() {
    }

    @And("el usuario selecciona donde quiere recibir su dinero: {string}")
    public void elUsuarioSeleccionaDondeQuiereRecibirSuDinero(String recibir_dinero) {


        if ("Entidad financiera en Perú".equals(recibir_dinero)) {



        } else if ("Entidad financiera en el extranjero".equals(recibir_dinero)) {



        }

    }

    @And("el usuario ingresa los datos de su domicilio \\({string}): {string}")
    public void elUsuarioIngresaLosDatosDeSuDomicilio(String tipo_domicilio, String valor) {



        if ("Departamento".equals(tipo_domicilio)) {
            // lógica para Departamento
        } else if ("Provincia".equals(tipo_domicilio)) {
            // lógica para Provincia
        } else if ("Distrito".equals(tipo_domicilio)) {
            // lógica para Distrito
        } else if ("Dirección".equals(tipo_domicilio)) {
            // lógica para Dirección
        }



    }

    @And("el usuario selecciona {string} para ingresar datos de su banco")
    public void elUsuarioSeleccionaParaIngresarDatosDeSuBanco(String mi_cuenta) {

        if ("Depósito en mi cuenta".equals(mi_cuenta)) {



        } else if ("No tengo cuenta".equals(mi_cuenta)) {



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




    }


    @And("el usuario hace clic en Continuar para ver el detalle")
    public void elUsuarioHaceClicEnContinuarParaVerElDetalle() {
    }

    @When("el usuario hace click en Registrar mi solicitud")
    public void elUsuarioHaceClickEnRegistrarMiSolicitud() {
    }

    @Then("el usuario valida que su solicitud se ha registrado con éxito")
    public void elUsuarioValidaQueSuSolicitudSeHaRegistradoConÉxito() {
    }




}
