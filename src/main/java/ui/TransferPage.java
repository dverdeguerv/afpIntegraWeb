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


}
