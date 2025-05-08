package com.sura.web.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.waits.WaitUntil;
import questions.ElementVisible;
import tasks.common.ClickElement;
import tasks.common.ClickElementJs;
import tasks.common.EnterText;
import tasks.common.WaitFor;
import tasks.voluntaryContributions.SelectOriginOfMoney;
import ui.*;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.is;

public class VoluntaryContributionsStepDefinitions {

    @And("el usuario selecciona la opción Abre o deposita a tu cuenta de Aportes Voluntarios")
    public void elusuarioseleccionalaopciónAbreodepositaatucuentadeAportesVoluntarios() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                DashboardPage.MY_PROCEDURES_OPTIONS_BUTTON,
                false,
                "Abre o deposita a tu cuenta de Aportes Voluntarios"));
    }

    @And("el usuario hace clic a Empecemos")
    public void elUsuarioHaceClicAEmpecemos() {
     //   theActorInTheSpotlight().attemptsTo(ClickElement.on(
      //          VoluntaryContributionsPage.LETS_BEGIN_BUTTON,
      //          false));
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(VoluntaryContributionsPage.LETS_BEGIN_BUTTON, isVisible())
                        .forNoMoreThan(30).seconds(), // Espera dinámica de hasta 15 segundos
                ClickElement.on(VoluntaryContributionsPage.LETS_BEGIN_BUTTON, false)
        );


    }

    @And("el usuario selecciona Abrir Una Cuenta {string}")
    public void elUsuarioSeleccionaAbrirUnaCuenta(String tipo_cuenta) {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.SELECT_VOLUNTARYCONTRIBUTIONTYPE_BUTTON,
                false,
                tipo_cuenta));
    }

    @And("el usuario hace clic en Continuar")
    public void elUsuarioHaceClicEnContinuar() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.CONTINUE_BUTTON,
                true
                ));
    }

    @And("el usuario elige el tipo de fondo {string}")
    public void elUsuarioEligeElTipoDeFondo(String tipo_fondo) {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.CHECKBOX_TYPEFUND,
                true,
                tipo_fondo));
    }

    @And("el usuario hace clic en Abrir Cuenta")
    public void elUsuarioHaceClicEnAbrirCuenta() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.BUTTON_OPENACCOUNT,
                true
                ));
    }

    @And("el usuario hace clic en Realizar depósito")
    public void elUsuarioHaceClicEnRealizarDepósito() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.MAKE_A_DEPOSIT_BUTTON,
                false
        ));
    }

    @Then("el usuario valida que la cuenta se haya creado correctamente")
    public void elUsuarioValidaQueLaCuentaSeHayaCreadoCorrectamente() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                VoluntaryContributionsPage.ACCOUNTCREATED_LABEL), is(true)));
    }

    @And("el usuario elige el tipo de deposito {string}")
    public void elUsuarioEligeElTipoDeDeposito(String tipo_deposito) {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.DEPOSIT_TYPE_RADIOBUTTON,
                false,
                tipo_deposito
        ));
    }

    @And("el usuario elige el banco {string}")
    public void elUsuarioEligeElBanco(String banco) {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.BANK_RADIOBUTTON,
                false,
                banco
        ));
    }

    @And("el usuario ingresa el monto que desea aportar de {string} soles")
    public void elUsuarioIngresaElMontoQueDeseaAportarDeSoles(String monto) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(
                VoluntaryContributionsPage.AMOUNT_INPUT,
                monto.trim()
        ));
    }

    @And("el usuario hace clic en Continuar para depositar")
    public void elUsuarioHaceClicEnContinuarParaDepositar() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(
                VoluntaryContributionsPage.CONTINUE_BUTTON_2,
                false
        ));
    }


    @And("el usuario selecciona {string} como país donde vive actualmente y el número de nit {string} si se requiera")
    public void elUsuarioSeleccionaComoPaísDondeViveActualmenteYElNúmeroDeNitSiSeRequiera(String pais, String nit) {

        theActorInTheSpotlight().attemptsTo(ClickElement.on(VoluntaryContributionsPage.COUNTRY_SELECT,false));
        theActorInTheSpotlight().attemptsTo(ClickElement.on(VoluntaryContributionsPage.COUNTRY_ITEM,false, pais));

        if (!nit.trim().isEmpty()){
            theActorInTheSpotlight().attemptsTo(EnterText.into(VoluntaryContributionsPage.IDENTITYTRIBUTTE_INPUT, nit.trim()));
        }

    }

    @And("el usuario selecciona {string} como país de origen del dinero que usará para sus operaciones")
    public void elUsuarioSeleccionaComoPaísDeOrigenDelDineroQueUsaráParaSusOperaciones(String pais) {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(VoluntaryContributionsPage.COUNTRYOPERATIONS_SELECT,false));
        theActorInTheSpotlight().attemptsTo(ClickElement.on(VoluntaryContributionsPage.COUNTRYOPERATIONS_ITEM,false, pais));
    }

    @And("el usuario selecciona {string} como origen del dinero")
    public void elUsuarioSeleccionaComoOrigenDelDinero(String valor_origen) {
        theActorInTheSpotlight().attemptsTo(SelectOriginOfMoney.withValues(valor_origen));
    }

    @And("el usuario marca el check de nacionalidad americana si tiene documento fiscal de EEUU {string}")
    public void elUsuarioMarcaElCheckDeNacionalidadAmericanaSiTieneDocumentoFiscalDeEEUU(String documento_eeuu) {
        if (!documento_eeuu.trim().isEmpty()){
            theActorInTheSpotlight().attemptsTo(ClickElement.on(VoluntaryContributionsPage.AMERICAN_NATIONALITY_CHECK,false));
            theActorInTheSpotlight().attemptsTo(EnterText.into(VoluntaryContributionsPage.ID_NATIONALITY_EEUU_INPUT, documento_eeuu));
        }
    }

    @And("el usuario marca el check de Ha sido investigado si tiene algún delito y lo detalla {string}")
    public void elUsuarioMarcaElCheckDeHaSidoInvestigadoSiTieneAlgúnDelitoYLoDetalla(String delitos) {
        if (!delitos.trim().isEmpty()){
            theActorInTheSpotlight().attemptsTo(ClickElement.on(VoluntaryContributionsPage.IS_INVESTIGATED_CHECK,false));
            theActorInTheSpotlight().attemptsTo(EnterText.into(VoluntaryContributionsPage.INVESTIGATED_DETAILS_INPUT, delitos));
        }
    }

    @And("el usuario marca el check de Acepto que la información es Confidencial {string}")
    public void elUsuarioMarcaElCheckDeAceptoQueLaInformaciónEsConfidencial(String acepta_info_conf) {
        if (acepta_info_conf.trim().equalsIgnoreCase("SI")){
            theActorInTheSpotlight().attemptsTo(ClickElement.on(VoluntaryContributionsPage.CONFIDENTIAL_INFO_CHECK,false));
        }
    }

    @And("el usuario marca {string} en el check de Me gustaría recibir más información sobre oportunidades de ahorro")
    public void elUsuarioMarcaEnElCheckDeMeGustaríaRecibirMásInformaciónSobreOportunidadesDeAhorro(String mas_informacion) {
        if (mas_informacion.trim().equalsIgnoreCase("SI")){
            theActorInTheSpotlight().attemptsTo(ClickElement.on(VoluntaryContributionsPage.MORE_INFO_CHECK,false));
        }
    }

    @When("el usuario hace la búsqueda de Abrir una cuenta de Aportes Aporte Voluntarios")
    public void elUsuarioHaceLaBúsquedaDeAbrirUnaCuentaDeAportesAporteVoluntarios() {
        theActorInTheSpotlight().attemptsTo(WaitFor.seconds(3));
        theActorInTheSpotlight().attemptsTo(ClickElementJs.on(HomePage.BUSQUEDA_ABRIR_CUENTA));
    }

    @And("el usuario hace clic en la opción Abrir una cuenta de Aportes Aporte Voluntarios")
    public void elUsuarioHaceClicEnLaOpciónAbrirUnaCuentaDeAportesAporteVoluntarios() {
        theActorInTheSpotlight().attemptsTo(WaitFor.seconds(3));
        theActorInTheSpotlight().attemptsTo(ClickElementJs.on(HomePage.BUTTON_ABRIR_CUENTA));

    }

    @And("el usuario hace clic en Ir al inicio")
    public void elUsuarioHaceClicEnIrAlInicio() {
        theActorInTheSpotlight().attemptsTo(WaitFor.seconds(10));
        theActorInTheSpotlight().attemptsTo(ClickElement.on(VoluntaryContributionsPage.BUTTON_IR_INICIO, true));

    }

    @Then("el usuario valida que tiene solicitud de aportes voluntarios en proceso")
    public void elUsuarioValidaQueTieneSolicitudDeAportesVoluntariosEnProceso() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                VoluntaryContributionsPage.MESSAGE_PROCESS_SOLICITUD), is(true)));
    }
}
