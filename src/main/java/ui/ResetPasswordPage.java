package ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class ResetPasswordPage {

    public static final Target BTN_RECOVER_PASSWORD = Target.the("Hacer el click en el Botón ¿Olvidé mi Contraseña?")
            .locatedBy("//span[text()='Olvidé mi contraseña']");

    public static final Target MESSAGE_EMAIL_VERIFICATION = Target.the("Mensaje de Verificación del Correo de Electrónico")
            .located(By.xpath("//div[@class='ContainerWithPersonsComponents_c_container_with_persons__gGqAd i-text-center i-text-white']//div[@class='i-spacing-4x i-body i-text-white']"));

    public static final Target BTN_SEARCH = Target.the("Hacer click en el boton buscar")
            .located(By.xpath("//*[@title = 'Buscar']"));

    public static final Target INP_NEW_PASSWORD = Target.the("Ingresa la nueva Contraseña")
            .located(By.id("inpNewPassword"));

    public static final Target MESSAGE_HAPPY_VERIFICATION_EMAIL = Target.the("Mensaje de verificación del de envío de correo para cambiar contraseña")
            .located(By.xpath("//div[text()='Te hemos enviado un correo para generar']"));

    public static final Target BTN_UNDERSTOOD = Target.the("Mensaje de verificación del cambio de contraseña exitoso")
            .located(By.xpath("//*[@class = 'Button_c_button__I_x2_ Button_c_button__SizeMedium__lNORL Button_c_button__container_theme__uEpvR  ']"));

    public static final Target BTN_SHOW_CONTENT = Target.the("Boton de mostrar contenido")
            .locatedBy("//button[text()='Mostrar contenido bloqueado']");

    public static final Target IMG_LINK_URL = Target.the("Click en la imagen de ingresa aqui")
            .located(By.xpath("(//*[@data-imagetype])[2]"));

    public static final Target OK_BUTTON = Target.the("Click al botón Entendido")
            .locatedBy("((//div[text()='Entendido'])/..)[3]");

    public static final Target CONTINUE_BUTTON = Target.the("Click al botón Entendido")
            .locatedBy("(//div[text()='Continuar']/..)");

    public static final Target MENSAJE_SUPERASTESINTENTOS = Target.the("Mensaje por usuario incorrecto")
            .locatedBy("//p[contains(text(),'Superaste el número de intentos.')]");

    public static final Target MENSAJE_BLOQUEO = Target.the("Mensaje por usuario incorrecto")
            .locatedBy("//div[contains(text(),'Por tu seguridad, hemos bloqueado temporalmente el ingreso a tu cuenta.')]");

    public static final Target BUTTON_CAMBIARCONTRASEÑA = Target.the("clic en botón cambiar contraseña")
            .locatedBy("//div[text()='Cambiar contraseña']/parent::button");

    public static final Target LABEL_GREAT = Target.the("great message")
            .locatedBy("//span[text()='¡Estupendo!']");

    public static final Target MESSAGE_UPDATE_DATA = Target.the("validar mensaje actualizar datos")
            .locatedBy("//h5[contains(text(),'Para actualizar tus datos validaremos tu identidad')]");

    public static Target CBO_TYPE_DOCUMENT = Target.the("Desplegable tipo de documento")
            .located(By.id("sltDocumentType"));

    public static Target CBO_ITEM_TYPE_DOCUMENT = Target.the("Selecciona el tipo de documento {0}")
            .locatedBy("//div[@id='dropdown_options_sltDocumentType']//li[@data-keyprop='{0}']");

    public static Target TXT_NUM_DOCUMENT = Target.the("Número de documento")
            .located(By.id("inpDocumentNumber"));

    public static final Target NEXT_BUTTON = Target.the("Botón siguiente")
            .located(By.xpath("//button[@type='submit']"));

    public static final Target BUTTON_MOSTRAR_OTRO_METODO = Target.the("Botón No es mi correo, mostrar otro método")
            .located(By.xpath("//div[text()='No es mi correo, mostrar otro método']/parent::button"));

    public static final Target BUTTON_NO_SON_TUS_DATOS_ACTUALIZALO = Target.the("Botón ¿No son tus datos? Actualízalos")
            .located(By.xpath("//div[text()='¿No son tus datos? Actualízalos']/parent::button"));
}

