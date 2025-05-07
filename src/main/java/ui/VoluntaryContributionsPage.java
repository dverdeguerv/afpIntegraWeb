package ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class VoluntaryContributionsPage {
    public static final Target LETS_BEGIN_BUTTON = Target.the("Empecemos")
            .locatedBy("//div[text()='Empecemos']/parent::button");

    public static final Target SELECT_VOLUNTARYCONTRIBUTIONTYPE_BUTTON = Target.the("Selecciona el tipo {0}")
            .locatedBy("//div[contains(@class,'i-hide-mobile')]//p[text()='{0}']/parent::div/following-sibling::button");

    public static final Target CONTINUE_BUTTON = Target.the("Continuar")
            .locatedBy("//div[text()='Continuar']/parent::button");

    public static final Target CHECKBOX_TYPEFUND = Target.the("Tipo de fondo {0}")
            .locatedBy("//h3[contains(text(),'{0}')]");

    public static final Target BUTTON_OPENACCOUNT = Target.the("Abrir Cuenta")
            .locatedBy("//div[text()='Abrir Cuenta']/parent::button");

    public static final Target ACCOUNTCREATED_LABEL = Target.the("Cuenta creada")
            .locatedBy("(//p[text()='Cuenta creada'])[1]");

    public static final Target MAKE_A_DEPOSIT_BUTTON = Target.the("Realizar deposito")
            .locatedBy("(//div[text()='Realizar depósito']/parent::button)[1]");

    public static final Target DEPOSIT_TYPE_RADIOBUTTON = Target.the("Tipo de deposito {0}")
            .locatedBy("//div[text()='{0}']/parent::div/parent::label");

    public static final Target BANK_RADIOBUTTON = Target.the("Selecciona el banco {0}")
            .locatedBy("//input[@type='radio' and @value='{0}']/parent::label");

    public static final Target AMOUNT_INPUT = Target.the("Monto")
            .located(By.id("inputAmount"));

    public static final Target CONTINUE_BUTTON_2 = Target.the("Continuar")
            .locatedBy("//div[text()='Continuar']/parent::button");

    public static final Target COUNTRY_SELECT = Target.the("País")
            .located(By.id("sltCountry"));

    public static final Target IDENTITYTRIBUTTE_INPUT = Target.the("Número de identificación tributaria (NIT)")
            .located(By.id("inpIdentityTributte"));

    public static final Target COUNTRYOPERATIONS_SELECT = Target.the("País de operaciones")
            .located(By.id("sltCountryOperations"));

    public static final Target AMERICAN_NATIONALITY_CHECK = Target.the("Check nacionalidad estadounidense")
            .locatedBy("//span[contains(text(),'Tienes nacionalidad estadounidense o eres ciudadano(a)')]");

    public static final Target ID_NATIONALITY_EEUU_INPUT = Target.the("Número de documento fiscal de EEUU")
            .located(By.id("inpHasNationalityEEUU"));

    public static final Target IS_INVESTIGATED_CHECK = Target.the("Check ha sido investigado o procesado")
            .locatedBy("//span[contains(text(),'Ha sido investigado o procesado')]");

    public static final Target INVESTIGATED_DETAILS_INPUT = Target.the("Detallar delito y estado de la investigación")
            .located(By.id("inpIsInvestigated"));

    public static final Target CONFIDENTIAL_INFO_CHECK = Target.the("Check acepta información es CONFIDENCIAL")
            .locatedBy("//span[contains(text(),'Acepto que la información brindada tiene carácter de Declaración Jurada CONFIDENCIAL')]");

    public static final Target MORE_INFO_CHECK = Target.the("Check recibir más información")
            .locatedBy("//span[contains(text(),'Me gustaría recibir información sobre otras oportunidades')]");

    public static final Target CONTINUE_BUTTON_3 = Target.the("Continuar")
            .locatedBy("//div[text()='Continuar']/parent::button");

    public static final Target GENERATE_TICKET_BUTTON = Target.the("Generar ticket")
            .locatedBy("//div[text()='Generar ticket']/parent::button");

    public static final Target GENERATED_YOUR_TICKET_LABEL = Target.the("¡Listo! Hemos generado tu ticket")
            .locatedBy("//p[text()='¡Listo! Hemos generado tu ticket']");

    public static final Target UNDERSTOOD_BUTTON = Target.the("Entendido")
            .locatedBy("//div[text()='Entiendo']/parent::button");

    public static final Target COUNTRY_ITEM = Target.the("País {0}")
            .locatedBy("//div[@id='dropdown_options_sltCountry']//li[text()='{0}']");

    public static final Target COUNTRYOPERATIONS_ITEM = Target.the("País de operaciones {0}")
            .locatedBy("//div[@id='dropdown_options_sltCountryOperations']//li[text()='{0}']");

    public static final Target ORIGIN_SELECT = Target.the("Origen del dinero desplegable número {0}")
            .locatedBy("(//input[@id='sltOrigin'])[{0}]");

    public static final Target ORIGINOPTIONS_ITEM = Target.the("Tipo de origen {0} para para el desplegable número {1}")
            .locatedBy("(//div[@id='dropdown_options_sltOrigin']//li[text()='{0}'])[{1}]");

    public static final Target ADD_OTHER_BUTTON = Target.the("Agregar otro origen del dinero")
            .locatedBy("//div[text()='Agregar otro']/parent::button");

    public static final Target BANK_INPUT = Target.the("Entidad financiera {0}")
            .locatedBy("(//input[@id='inpEntity'])[{0}]");

    public static final Target BUTTON_IR_INICIO = Target.the("Botón ir a inicio")
            .locatedBy("(//span[text()='Ir al Inicio'])[1]");

    public static final Target MESSAGE_PROCESS_SOLICITUD = Target.the("Mensaje ya tiene solicitud proceso")
            .locatedBy("(//div[contains(text(),'ya tienes una solicitud de apertura')])[1]");

}