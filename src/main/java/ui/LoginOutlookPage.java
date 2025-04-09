package ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class LoginOutlookPage {

    public static final Target INP_EMAIL_USER = Target.the("Ingresar el usuario del correo")
            .located(By.xpath("//input[@name='loginfmt'] | //input[@type='email']"));
    public static final Target NEXT_BUTTON = Target.the("next button")
            .located(By.xpath("//*[@type='submit']"));
    public static final Target BTN_SEND_EMAIL = Target.the("send email button")
            .locatedBy("//*[contains(text(), '{0}')]/..");
    public static final Target INP_PASSWORD_USER = Target.the("Enter Password Email Outlook")
            .locatedBy("//input[@name='passwd']");
    public static final Target BTN_YES_NOT_OPTION = Target.the("Click en el botón '{0}' recordar sesión")
            .locatedBy("//input[@value='{0}']");

}
