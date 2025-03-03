package ui;

import net.serenitybdd.screenplay.targets.Target;

public class DashboardPage {

    public static final Target MY_PROCEDURES_BUTTON = Target.the("Mis trámites")
            .locatedBy("//a[@href='/mis-tramites']");

    public static final Target CHANGE_YOUR_TYPE_FUND_BUTTON = Target.the("Cambia tu tipo de fondo")
            .locatedBy("//div[text()='Cambia tu Tipo de ']/../..//button[not(@disabled)]");

    public static final Target MODAL_BUTTON = Target.the("Botón del modal")
            .locatedBy("//div[contains(@class,'IsOpen')]//button");

    public static final Target MY_PROCEDURES_OPTIONS_BUTTON = Target.the("Mis trámites opción: {0}")
            .locatedBy("//div[text()='{0}']/../..//button[not(@disabled)]");

}
