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

    public static final Target DATE_MAIL_MAIN = Target.the("Fecha Hora correo")
            .locatedBy("(//div[@role='option'])[1]//span[contains(@title,':')]");

    public static final Target DATE_MAIL_SPAM = Target.the("Fecha Hora correo")
            .locatedBy("(//div[@role='option'])[1]//span[contains(@title,':')]");

    public static final Target DATE_FISRT_MAIL = Target.the("Fecha Hora del primero correo")
            .locatedBy("((//div[@role='option'])[1]//span[@title])[last()]");

    public static final Target FILE_OPCIONS = Target.the("Desplegable de carpetas")
            .locatedBy("//span[@id='searchScopeButtonId-option']");

    public static final Target FILE_OPCIONS_ITEM = Target.the("Seleccionar Carpeta {0}")
            .locatedBy("//div[@id='searchScopeButtonId-list']//span[text()='{0}']");

    public static final Target DATE_MAIL = Target.the("Fecha del correo")
            .locatedBy("//div[@data-testid='SentReceivedSavedTime']");

    public static final Target MAIL_ITEM = Target.the("Correo número {0}")
            .locatedBy("(//div[@role='option'])[{0}]");


    public static final Target TAB_MAIL = Target.the("Pestaña Correo")
            .locatedBy("//button[@role='tab' and @name='Correo']");

}
