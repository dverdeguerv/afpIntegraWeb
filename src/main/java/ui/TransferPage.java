package ui;

import net.serenitybdd.screenplay.targets.Target;

public class TransferPage {

    public static final Target CAMBIARMEAQUI_CABECERA = Target.the("clic en botón cambiarme aquí cabecera")
            .locatedBy("//a[@id='cambiarme_aqui_header']");

    public static final Target CAMBIARMEAQUI_BANNER = Target.the("clic en botón cambiarme aquí banner")
            .locatedBy("//a[@id='cambiarme_aqui_segundo']");

    public static final Target CAMBIARMEAQUI_CARRUSEL = Target.the("clic en botón cambiarme aquí carrusel")
            .locatedBy("//a[@id='cambiarme_aqui_tercero']");

    public static final Target CAMBIARMEAQUI_CONTENEDOR = Target.the("clic en botón cambiarme aquí contenedor")
            .locatedBy("(//div[text()='Cambiarme aquí'])[4]/parent::a");

    public static final Target CAMBIARMEAQUI_PIE = Target.the("clic en botón cambiarme aquí pie de página")
            .locatedBy("(//div[text()='Cambiarme aquí'])[6]/parent::a");

    public static final Target VALIDAR_SOLICITUD = Target.the("valida pantalla inicio de solicitud")
            .locatedBy("(//p[contains(text(), '¡Empecemos con tu cambio a AFP Integra!')])[1]");

    public static final Target BUTTON_CONTINUAR_1 =
            Target.the("Botón Continuar")
            .locatedBy("//div[text()='Continuar']/parent::button");

    public static final Target RADIOBUTTON_TRANSFER =
            Target.the("Radio button {0}")
                    .locatedBy("//div[text()='{0}']/parent::div/parent::label");

    public static final Target CHECK_ACTIVIDAD_ECONOMIA_ADICIONAL =
            Target.the("Check 'Realizo alguna actividad económica adicional'")
                    .locatedBy("//span[text()='Realizo alguna actividad económica adicional']");

    public static final Target CHECK_ACEPTO_ESTAR_INFORMADO =
            Target.the("Check 'Acepto estar informado sobre la rentabilidad y comisiones de AFP Integra'")
                    .locatedBy("//span[starts-with(text(),'Acepto estar informado sobre la ')]");

    public static final Target CHECK_HE_DESEPENIADO_CARGO_PUBLICO_5_ANIOS =
            Target.the("Check 'He desempeñado algún cargo público nacional o internacional en los últimos 5 años'")
                    .locatedBy("//span[text()='He desempeñado algún cargo público nacional o internacional en los últimos 5 años']");

    public static final Target CHECK_TENGO_NACIONALIDAD_ESTADOUNIDENSE =
            Target.the("Check 'Tengo nacionalidad estadounidense o soy ciudadano/a, residente o permanezco más de 180 días en EEUU'")
                    .locatedBy("//span[text()='Tengo nacionalidad estadounidense o soy ciudadano/a, residente o permanezco más de 180 días en EEUU']");

    public static final Target INPUT_ACTIVIDAD_ECONOMICA_ADICIONAL =
            Target.the("Cuadro de texto Actididad economica adicional")
                    .locatedBy("//input[@id='inpAditionalEconomicActivity']");

    public static final Target INPUT_CARGO_PUBLIC_O_INTER =
            Target.the("Cuadro de texto Cargo Naciona o Internacional")
                    .locatedBy("//input[@id='inpPosition']");

    public static final Target INPUT_INSTITUCION_PUBLIC_O_INTER =
            Target.the("Cuadro de texto Institución Naciona o Internacional")
                    .locatedBy("//input[@id='inpInstitutionName']");

    public static final Target LABEL_FIRMA_CONTRATO_SELFIE =
            Target.the("Label Firma tu contrato con un selfie")
                    .locatedBy("//p[text()='Firma tu contrato con un selfie']");
}