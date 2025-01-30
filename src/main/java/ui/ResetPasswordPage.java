package ui;


import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class ResetPasswordPage {
    public static final Target BTN_RECOVER_PASSWORD = Target.the("Hacer el click en el Botón ¿Olvidé mi Contraseña?")
            .located(By.xpath("(//*[@class='i-text-aqua i-cursor-pointer i-small-medium'])[1]"));
    public static final Target MESSAGE_EMAIL_VERIFICATION = Target.the("Mensaje de Verificación del Correo de Electrónico")
            .located(By.xpath("//div[@class='ContainerWithPersonsComponents_c_container_with_persons__gGqAd i-text-center i-text-white']//div[@class='i-spacing-4x i-body i-text-white']"));
    public static final Target INP_EMAIL_USER = Target.the("Ingresar el usuario del correo")
            .located(By.id("i0116"));
    public static final Target NEXT_BUTTON = Target.the("next button")
            .located(By.xpath("//*[@type='submit']"));
    public static final Target BTN_SEND_EMAIL = Target.the("send email button")
            .locatedBy("//*[contains(text(), '{0}')]/..");
    public static final Target INP_PASSWORD_USER = Target.the("Enter Password Email Outlook")
            .located(By.id("i0118"));
    public static final Target BTN_YES_NOT_OPTION = Target.the("Click en el botón '{0}' recordar sesión")
            .locatedBy("//input[@value='{0}']");
    public static final Target INP_SEARCH_TITLE = Target.the("Buscar el correo para cambiar la contraseña")
            .located(By.id("topSearchInput"));
    public static final Target BTN_SEARCH = Target.the("Hacer click en el boton buscar")
            .located(By.xpath("//*[@title = 'Buscar']"));
    public static final Target SELECT_FIRST_EMAIL = Target.the("Seleciona el correo mas reciente")
            .locatedBy("(//div[@title='Todos los resultados' or @title='Resultados principales']/ancestor::div[@data-animatable='true']//following-sibling::div[@id])[{0}]");
    public static final Target CLICK_URL_CHOOSE = Target.the("Hace click en la URL")
            .located(By.xpath("//*[@class = 'ms-outlook-linkify']/.."));
    public static final Target INP_NEW_PASSWORD = Target.the("Ingresa la nueva Contraseña")
            .located(By.id("inpNewPassword"));
    public static final Target MESSAGE_HAPPY_VERIFICATION_EMAIL = Target.the("Mensaje de verificación del cambio de contraseña exitoso")
            .located(By.xpath("//span[@class = 'i-body-medium i-text-blue']"));
    public static final Target BTN_UNDERSTOOD = Target.the("Mensaje de verificación del cambio de contraseña exitoso")
            .located(By.xpath("//*[@class = 'Button_c_button__I_x2_ Button_c_button__SizeMedium__lNORL Button_c_button__container_theme__uEpvR  ']"));
    public static final Target BTN_SHOW_CONTENT = Target.the("Boton de mostrar contenido")
            .located(By.xpath("(//*[@class = 'fui-MessageBarActions r1t4x98y ___91fxuk0 f1e8xxv9 f1gaxbfw fqcjy3b fibjyge f1p3vkop'])/button[2]"));
    public static final Target IMG_LINK_URL = Target.the("Click en la imagen de ingresa aqui")
            .located(By.xpath("(//*[@data-imagetype])[2]"));
    public static final Target OK_BUTTON = Target.the("Click al botón Entendido")
            .locatedBy("((//div[text()='Entendido'])/..)[3]");
    public static final Target CONTINUE_BUTTON = Target.the("Click al botón Entendido")
            .locatedBy("(//div[text()='Continuar']/..)");
}

