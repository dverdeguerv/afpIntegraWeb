package ui;

import net.serenitybdd.screenplay.targets.Target;

public class OutlookPage {

    public static final Target LBL_SECURITY_CODE = Target.the("security code")
            .locatedBy("//td[@class='x_code']//div//p");

    public static final Target BTN_SEARCH = Target.the("botón search")
            .locatedBy("//button[@title='Buscar']");

    public static final Target TXT_SEARCH = Target.the("búsqueda")
            .locatedBy("//input[@id='topSearchInput']");

    public static final Target SELECT_FIRST_EMAIL_1 = Target.the("Seleciona el correo mas reciente")
            .locatedBy("//div[@title='Todos los resultados']/ancestor::div[@data-animatable='true']//following-sibling::div[@id]");

    public static final Target SELECT_FIRST_EMAIL_2 = Target.the("Seleciona el correo mas reciente")
            .locatedBy("//div[@title='Resultados principales']/ancestor::div[@data-animatable='true']//following-sibling::div[@id]");

    public static final Target BUTTON_SPAM = Target.the("SPAM")
            .locatedBy("//span[text()='Correo no deseado']/parent::div");

    public static final Target WIDE_CONTENT = Target.the("Contenido")
            .locatedBy("//div[@class='wide-content-host']");

    public static final Target ACCOUNT_1 = Target.the("Primera cuenta")
            .locatedBy("(//div[@role='listitem']//img)[1]");


}
