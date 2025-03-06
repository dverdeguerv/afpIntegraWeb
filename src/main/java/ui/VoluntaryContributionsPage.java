package ui;

import net.serenitybdd.screenplay.targets.Target;

public class VoluntaryContributionsPage {
    public static final Target LETS_BEGIN_BUTTON = Target.the("Empecemos")
            .locatedBy("//div[text()='Empecemos']");

    public static final Target SELECT_VOLUNTARYCONTRIBUTIONTYPE_BUTTON = Target.the("Selecciona el tipo {0}")
            .locatedBy("//div[contains(@class,'i-hide-mobile')]//p[text()='{0}']/parent::div/following-sibling::button");

}