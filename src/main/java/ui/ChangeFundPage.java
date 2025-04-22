package ui;

import net.serenitybdd.core.pages.ResolvableElement;
import net.serenitybdd.screenplay.targets.Target;

public class ChangeFundPage {

    public static final Target YES_LETS_START_BUTTON = Target.the("Sí, empecemos")
            .locatedBy("//div[text()='Sí, empecemos']/..");

    public static final Target TYPE_FUND_AND_FUND_RADIOBUTTON = Target.the("Tipo de fondo {0} y fondo {1}")
            .locatedBy("//div[text()='{0}']/../..//div[@class='i-text-left']//h4[text()='{1}']");

    public static final Target ACCEPT_TERMS_CHECKBOX = Target.the("Aceptar términos y condiciones")
            .locatedBy("//input[@id='checkAcceptTerms']/..");

    public static final Target CONTINUE_BUTTON_1 = Target.the("Continuar")
            .locatedBy("(//button//div[text()='Continuar'])[1]/..");

    public static final Target CONTINUE_BUTTON_2 = Target.the("Continuar")
            .locatedBy("(//button//div[text()='Continuar'])[2]/..");

    public static final Target SECURITY_CODE_FIELD = Target.the("Código de seguridad nro{0}")
            .locatedBy("//input[@id='inputtokencode{0}']");

    public static final Target VALIDATE_CODE_BUTTON = Target.the("Válidar código")
            .locatedBy("//button//div[text()='Validar código']/..");

    public static final Target H5_LABEL = Target.the("Válidar el téxto {0}")
            .locatedBy("//h5[text()='{0}']");

    public static final Target LBL_MESSAGE_CHANGE_FUND = Target.the("Válidar el mensaje {0}")
            .locatedBy("(//p[contains(text(),'{0}')])[1]");

    public static final Target BUTTON_CAMBIAR_FONDO = Target.the("Botón cambiar fondo")
            .locatedBy("(//div[text()='Cambiar tu Tipo de Fondo'])[1]");
    //(//div[@class='CardComponent_c_card__icon_container__yPujY'])[24]//*[@class='FormalitiesHomeSection_s_formalities_home__modal_icon__6GyAH']
//(//*[local-name()='svg' and contains(@class, 'FormalitiesHomeSection')])[24]
    public static final Target BUTTON_INICIAR_TRAMITE = Target.the("Botón iniciar trámite")
            .locatedBy("//div[contains(text(),'Iniciar trámite')]/parent::a");


}
