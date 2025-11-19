package ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class OnboardingPage {

    public static final Target BUTTON_SOLICITAR_RETIRO = Target.the("Solicitar Retiro")
            .located(By.xpath("//div[text()='Solicitar retiro']/parent::button"));

    public static final Target BUTTON_INGRESAR =
            Target.the("Ingresar")
            .located(By.xpath("//div[text()='Ingresar']/parent::button"));


    public static final Target MODAL_ONBOARDING = Target.the("Modal")
            .locatedBy("//body[contains(@class, 'Modal_isOpenModal')]//div[contains(@class,'IsOpen')]");

}
