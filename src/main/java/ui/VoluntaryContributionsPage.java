package ui;

import net.serenitybdd.screenplay.targets.Target;

public class VoluntaryContributionsPage {
    public static final Target LETS_BEGIN_BUTTON = Target.the("Empecemos")
            .locatedBy("//div[text()='Empecemos']/parent::button");

    public static final Target SELECT_VOLUNTARYCONTRIBUTIONTYPE_BUTTON = Target.the("Selecciona el tipo {0}")
            .locatedBy("//div[contains(@class,'i-hide-mobile')]//p[text()='{0}']/parent::div/following-sibling::button");

    public static final Target CONTINUE_BUTTON = Target.the("Continuar")
            .locatedBy("//div[text()='Continuar']/parent::button");

    public static final Target CHECKBOX_TYPEFUND = Target.the("Tipo de fondo {0}")
            .locatedBy("//h3[contains(text(),'{0}')]");

    public static final Target BUTTON_OPENACCOUNT = Target.the("Abrir Cuenta")
            .locatedBy("//div[text()='Abrir Cuenta']/parent::button");

    public static final Target ACCOUNTCREATED_LABEL = Target.the("Cuenta creada")
            .locatedBy("(//p[text()='Cuenta creada'])[1]");



}