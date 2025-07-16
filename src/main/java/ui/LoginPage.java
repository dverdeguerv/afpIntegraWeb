package ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target PASSWORD_FIELD = Target.the("Enter Password")
            .located(org.openqa.selenium.By.id("inpPassword"));

    public static final Target USERNAME_FIELD = Target.the("Enter Username")
            .located(org.openqa.selenium.By.id  ("inpDocumentNumber"));

    public static final Target LOGIN_BUTTON = Target.the("Click on the login button")
            .located(By.xpath("//button[@type='submit']"));

    public static final Target MENSAJE_PASSWORD_ERROR = Target.the("Message Invalid Password")
            .located(By.xpath("//div[contains(@class,'Alert_c_alert')]"));

    public static final Target VALIDAR_MENSAJE_DATOSINCORRECT = Target.the("Mensaje por usuario incorrecto")
            .locatedBy("//li[contains(text(),'Puede que no hayas ingresado correctamente')]");

    public static final Target DOCUMENT_TYPE_DROPDOWN = Target.the("Document Type Dropdown")
            .located(By.id("sltDocumentType"));

    public static final Target CLICK_OPTION_TYPE_DROPDOWN = Target.the("Click drop down option")
            .locatedBy("//li[@data-keyprop='{0}']");

    public static final Target VALIDAR_MENSAJE_USER_INVALIDO = Target.the("Mensaje usuario inválido")
            .locatedBy("//li[contains(text(),'Puede que no hayas ingresado correctamente tus datos o que no seas cliente de AFP Integra.')]");
}
