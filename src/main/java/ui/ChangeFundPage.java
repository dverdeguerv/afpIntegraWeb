package ui;

import net.serenitybdd.screenplay.targets.Target;

public class ChangeFundPage {

    public static final Target YES_LETS_START_BUTTON = Target.the("Sí, empecemos")
            .locatedBy("//div[text()='Sí, empecemos']/..");

    public static final Target TYPE_FUND_AND_FUND_RADIOBUTTON = Target.the("Tipo de fondo {0} y fondo {1}")
            .locatedBy("//div[text()='{0}']/../..//div[@class='i-text-left']//h4[text()='{1}']");

    public static final Target ACCEPT_TERMS_CHECKBOX = Target.the("Aceptar términos y condiciones")
            .locatedBy("//input[@id='checkAcceptTerms']");

    public static final Target CONTINUE_BUTTON = Target.the("Continuar")
            .locatedBy("(//button//div[text()='Continuar'])[1]/..");

    public static final Target SECURITY_CODE_FIELD = Target.the("Código de seguridad nro{0}")
            .locatedBy("//input[@id='inputtokencode{0}']");

    public static final Target VALIDATE_CODE_BUTTON = Target.the("Válidar código")
            .locatedBy("//button//div[text()='Validar código']");

}
