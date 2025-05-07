package ui;

import net.serenitybdd.screenplay.targets.Target;

public class HomePage {

    public static final Target BUTTON_HAZTE_CLIENTE = Target.the("clic en botón hazte cliente")
            .locatedBy("//button[@id='home__show_modal__become_a_customer']");

    public static final Target BUTTON_CAMBIATE_YA = Target.the("clic en botón cámbiate ya")
            .locatedBy("//a[@id='home__modal__change_to_integra']");

    public static final Target BUTTON_HAZTE_CLIENTE_LOGIN = Target.the("clic en botón cámbiate ya agencia digital")
            .locatedBy("//p[text()='Hazte cliente']");

    public static final Target BUTTON_RECUPERAR_CONTRASENA = Target.the("click en Botón recuperar contraseña")
            .locatedBy("(//div[text()='Crear o recuperar tu contraseña'])[1]");

    public static final Target BUTTON_CAMBIAR_CONTRASENA = Target.the("click en cambiar contraseña")
            .locatedBy("//div[contains(text(),'Cambiar contraseña')]/parent::a");

    public static final Target BUSQUEDA_ABRIR_CUENTA = Target.the("clik para buscar la opción abrir cuenta")
            .locatedBy("(//li[@data-testid='indicator'])[2]");

    public static final Target BUTTON_ABRIR_CUENTA = Target.the("click en botón abrir cuenta de aportes voluntarios")
            .locatedBy("(//div[contains(text(),'Abrir una cuenta de Aportes Voluntarios')])[1]");


}
