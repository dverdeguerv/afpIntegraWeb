package ui;

import net.serenitybdd.screenplay.targets.Target;

public class HomePage {

    public static final Target BUTTON_HAZTE_CLIENTE = Target.the("clic en botón hazte cliente")
            .locatedBy("//button[@id='home__show_modal__become_a_customer']");

    public static final Target BUTTON_CAMBIATE_YA = Target.the("clic en botón cámbiate ya")
            .locatedBy("//a[@id='home__modal__change_to_integra']");

    public static final Target BUTTON_CAMBIATE_YA_LOGIN = Target.the("clic en botón cámbiate ya agencia digital")
            .locatedBy("//p[text()='Hazte cliente']");


}
