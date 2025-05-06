package ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class WithdrawVoluntaryContributionsPage {

    public static final Target CHKBUTTON_WITHDRAWTYPE = Target.the("Tipo de retiro {0}")
            .locatedBy("//p[text()='Selecciona el tipo de retiro']/following-sibling::div//div[text()='{0}']");

    public static final Target AMOUNT_WITHDRAWTYPE = Target.the("Monto retiro")
            .located(By.id("inpAmount"));

    public static final Target CHECKBOX_BANK = Target.the("Banco {0}")
            .locatedBy("//input[@name='radioBank' and @value='{0}']/..");

    public static final Target LABEL_TYPEACCOUNT = Target.the("Tipo de cuenta")
            .locatedBy("//input[@id='sltTypeAccount']/parent::div");

    public static final Target SELECT_TYPEACCOUNT = Target.the("Seleccionar Tipo de cuenta")
            .locatedBy("//ul/li[text()='{0}']");

    public static final Target INPUT_ACCOUNTNUMBER = Target.the("Número de cuenta")
            .located(By.id("inpBankAccount"));

    public static final Target INPUT_CCINUMBER = Target.the("Número CCI")
            .located(By.id("inpCci"));

    public static final Target CHECK_TERMS_AND_CONDITIONS = Target.the("Check terminos y condiciones")
            .locatedBy("//p[contains(text(),'He leído y acepto los ')]");

    public static final Target BUTTON_CONTINUAR = Target.the("Continuar")
            .locatedBy("(//div[text()='Continuar']/parent::button)[1]");

    public static final Target BUTTON_CONTINUAR_2 = Target.the("Continuar")
            .locatedBy("(//div[text()='Continuar']/parent::button)[2]");

    public static final Target CONFIRM_WITHDRAW_BUTTON = Target.the("Confirmar retiro")
            .locatedBy("//button//div[text()='Confirmar retiro']/..");

    public static final Target LABEL_ERROR_MESSAGE = Target.the("Mensaje de error {0}")
            .locatedBy("(//span[contains(@class,'error') and text()='{0}'])[1]");

    public static final Target LABEL_SECURITYCODE_ERROR_MESSAGE = Target.the("Mensaje de error de código de seguridad {0}")
            .locatedBy("//p[contains(text(),'{0}')]");

    public static final Target BUTTON_ENTENDIDO = Target.the("Click en boton entendido")
            .locatedBy("//div[@class='Modal_c_modal__VTsr3 Modal_c_modal__IsOpen__irDTM    ']/descendant::button[@class='Button_c_button__I_x2_  Button_c_button__container_theme__uEpvR  ']");

    public static final Target LABEL_MESSAGE_SALDOMINIMO = Target.the("Mensaje informativo {0}")
            .locatedBy("//div[contains(@class,'i-text-center') and text()='{0}']");

    public static final Target BUSQUEDA_RETIRO_VOLUNTARIO = Target.the("Búsqueda de retiro de aportes voluntarios desde página principal")
            .locatedBy("(//li[@data-testid='indicator'])[6]");

    public static final Target BUTTON_RETIRO_VOLUNTARIO = Target.the("Botón retiro voluntario desde página principal")
            .locatedBy("(//div[text()='Retirar de tu cuenta de Aportes Voluntarios'])[2]");



}
