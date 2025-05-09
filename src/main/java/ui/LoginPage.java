package ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {
    // Cambia el selector a By.cssSelector
    public static final Target DOCUMENT_TYPE_DROPDOWN = Target.the("dropdown de tipo de documento")
            .located(By.cssSelector(".Dropdown_c_dropdown__relative__UtAAQ"));

    // Asegúrate de que este selector también es correcto
    public static final Target CLICK_OPTION_TYPE_DROPDOWN = Target.the("opción del dropdown")
            .locatedBy("//li[@data-keyprop='{0}']");

    public static final Target PASSWORD_FIELD = Target.the("Aceptar Cookies")
            .located(org.openqa.selenium.By.id("inpDocumentNumber"));
    public static final Target USERNAME_FIELD = Target.the("Aceptar Cookies")
            .located(org.openqa.selenium.By.id  ("inpPassword"));

    public static final Target LOGIN_BUTTON = Target.the("click dropdown de tipo de documento")
            .located(By.className("Button_c_button__text__1E4uC"));

    public static final Target MENSAJE_PASSWORD_ERROR = Target.the("Message Invalid Password")
            .located(By.xpath("//div[contains(@class,'Alert_c_alert')]"));

    public static final Target VALIDAR_MENSAJE_DATOSINCORRECT = Target.the("Mensaje por usuario incorrecto")
            .locatedBy("//li[contains(text(),'Puede que no hayas ingresado correctamente')]");

}
