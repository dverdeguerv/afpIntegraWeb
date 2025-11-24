package ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class Withdraw4UITPage {

    public static final Target TEXTBOX_MONTO =
            Target.the("Cuadro de texto monto")
            .located(By.id("inpAmount"));

    public static final Target INPUT_SUBIR_IMAGEN =
            Target.the("Cuadro para subir imagen")
                    .locatedBy("//input[@name='upload-file-registry-desk']");

    public static final Target TEXTBOX_MONTO_APV =
            Target.the("Cuadro de texto monto apv")
                    .located(By.id("inpAmountApv"));

    public static final Target RADIOBUTTON_4UIT =
            Target.the("Radio button {0}")
                    .locatedBy("//div[text()='{0}']/parent::div/parent::label");

    public static final Target BUTTON_CONTINUAR_1 =
            Target.the("Botón continuar")
                    .locatedBy("(//div[text()='Continuar']/parent::button)[1]");

    public static final Target BUTTON_CONTINUAR_2 =
            Target.the("Botón continuar")
                    .locatedBy("(//div[text()='Continuar']/parent::button)[2]");

    public static final Target DESPLEGABLE_4UIT =
            Target.the("Desplegable {0}")
                    .locatedBy("//label[contains(text(),'{0}')]/parent::div/parent::div/input");

    public static final Target ITEM_DESPLEGABLE_4UIT =
            Target.the("Desplegable id: {0} Item {1}")
                    .locatedBy("//div[@id='{0}']//p[text()='{1}']");

    public static final Target TEXTBOX_DIRECCION =
            Target.the("Cuadro de texto dirección")
                    .located(By.id("inpAddress"));

    public static final Target TEXTBOX_DIRECCION_RESIDENCIA =
            Target.the("Cuadro de texto dirección de residencia")
                    .located(By.id("inpAddressResidence"));

    public static final Target DESPLEGABLE_BANCO =
            Target.the("Desplegable Banco")
                    .located(By.id("sltBank"));

    public static final Target DESPLEGABLE_TIPO_FONDO =
            Target.the("Desplegable Tipo de fondo")
                    .located(By.id("sltFundApv"));

    public static final Target TEXTBOX_NRO_CTA =
            Target.the("Cuadro de texto NRO. CTA.")
                    .located(By.id("inpBankAccount"));

    public static final Target BUTTON_REGISTRAR_SOLICITUD =
            Target.the("Botón registrar solicitud")
                    .locatedBy("//div[text()='Registrar mi solicitud']/parent::button");

    public static final Target LABEL_SOLICITUD_REGISTRADA_EXITO =
            Target.the("Texto te solicitud se ha registrado con éxito")
                    .locatedBy("//h1[text()='Tu solicitud se ha registrado con éxito']");

    public static final Target TEXTBOX_CIUDAD_RESIDENCIA =
            Target.the("Cuadro de Ciudad residencia")
                    .located(By.id("inpCityResidence"));

    public static final Target TEXTBOX_BANCO_DESTINO =
            Target.the("Cuadro de texto Banco destino")
                    .locatedBy("//label[text()='Banco destino']/parent::div/parent::div/input");

    public static final Target TEXTBOX_CIUDAD_BANCO =
            Target.the("Cuadro de texto Ciudad de banco destino")
                    .locatedBy("//label[text()='Ciudad de banco destino']/parent::div/parent::div/input");

    public static final Target TEXTBOX_NOMBRE_BANCO =
            Target.the("Cuadro de texto Nombres registrados en el banco")
                    .locatedBy("//label[text()='Nombres registrados en el banco']/parent::div/parent::div/input");

    public static final Target TEXTBOX_APELLIDOS_BANCO =
            Target.the("Cuadro de texto Apellidos registrados en el banco")
                    .locatedBy("//label[text()='Apellidos registrados en el banco']/parent::div/parent::div/input");

    public static final Target TEXTBOX_NRO_CUENTA_DESTINO =
            Target.the("Cuadro de texto nro cuenta destino")
                    .located(By.id("inpAccountNumberDestination"));

    public static final Target TEXTBOX_NRO_SWIFT_BIC =
            Target.the("Cuadro de texto NRO SWIFT BIC")
                    .located(By.id("inpOption1"));

    public static final Target TEXTBOX_num_Tipo_ABA_o_IBAN =
            Target.the("Cuadro de texto num_Tipo_ABA_o_IBAN")
                    .located(By.id("inpOption2"));

    public static final Target TEXTBOX_Tipo_CLABE_o_Transit_Number =
            Target.the("Cuadro de texto Tipo_CLABE_o_Transit_Number")//input[@name='upload-file-registry-desk']
                    .located(By.id("inpOption3"));

    public static final Target LABEL_NECESITA_UNA_CUENTA =
            Target.the("Texto NECESITA_UNA_CUENTA")
                    .locatedBy("//span[text()='Vuelve a ingresar tu solicitud cuando tengas una cuenta.']");

    public static final Target BUTTON_COMO_VA_MI_SOLICITUD =
            Target.the("Botón cómo va mi solicitud")
                    .locatedBy("//div[text()='¿Cómo va mi solicitud de retiro?']/parent::button");

    public static final Target LABEL_ESTE_ES_EL_ESTADO_DE_MI_SOLICITUD =
            Target.the("Label este es el estado de mi solicitud")
                    .locatedBy("//p[text()='Este es el estado de tu solicitud']");

    public static final Target LABEL_ESTADO_SOLICITUD =
            Target.the("Label estado solicitud {0}")
                    .locatedBy("//p[@class='i-body' and text()='Estado del ']/following-sibling::div//span[text()='{0}']");


}
