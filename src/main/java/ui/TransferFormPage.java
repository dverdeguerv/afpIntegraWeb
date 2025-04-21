package ui;

import net.serenitybdd.screenplay.targets.Target;

public class TransferFormPage {

    public static final Target INPUT_DNI = Target.the("escribir DNI")
            .locatedBy("//input[@data-testid='inpDocumentNumber']");

    public static final Target INPUT_CORREO = Target.the("escribir correo")
            .locatedBy("//input[@data-testid='inpEmail']");

    public static final Target INPUT_CONFIRMAR_CORREO = Target.the("escribir confirmar correo")
            .locatedBy("//input[@data-testid='inpRepeatEmail']");

    public static final Target INPUT_CELULAR = Target.the("escribir celular")
            .locatedBy("//input[@data-testid='inpMobilephoneNumber']");

    public static final Target CHECK_INFO = Target.the("selecciona el check")
            .locatedBy("//p[contains(text(),'Para recibir mejores oportunidades de ahorro e inversión, autorizo los ')]/parent::span");

    public static final Target BUTTON_CONTINUAR = Target.the("click en el botón continuar")
            .locatedBy("//button//div[text()='Continuar']/..");

    public static final Target  TEXT_VALIDAR = Target.the("validar texto al iniciar transferir AFP Integra")
            .locatedBy("//div[contains(@class,'i-body') and contains(text(),'{0}')]");


}
