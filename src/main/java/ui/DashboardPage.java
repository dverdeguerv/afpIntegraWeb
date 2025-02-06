package ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class DashboardPage {

    public static final Target MY_PROCEDURES_BUTTON = Target.the("Mis trámites")
            .locatedBy("//a[@href='/mis-tramites']");

    public static final Target CHANGE_YOUR_TYPE_FUND_BUTTON = Target.the("Cambia tu tipo de fondo")
            .locatedBy("//div[text()='Cambia tu Tipo de ']/../..//button[not(@disabled)]");


}
