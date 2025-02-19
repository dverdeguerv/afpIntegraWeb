package tasks.changeFund;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ChangeFundPage;

public class EnterSecurityCodeInFields implements Task {
    private final String securityCode;

    public EnterSecurityCodeInFields(String securityCode) {
        this.securityCode = securityCode;
    }

    @Override
    @Step("{0} ingresa el código de seguridad en los campos correspondientes")
    public <T extends Actor> void performAs(T actor) {
        // Asegurarse de que el código de seguridad tiene 6 caracteres
        if (securityCode.length() != 6) {
            throw new IllegalArgumentException("El código de seguridad debe tener 6 caracteres");
        }

        // Validar que el primer campo de seguridad exista
        actor.attemptsTo(
                WaitUntil.the(ChangeFundPage.SECURITY_CODE_FIELD.of("1"), WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds()
        );

        // Iterar sobre cada carácter del código y colocarlo en el cuadro de texto correspondiente
        for (int i = 0; i < 6; i++) {
            String character = String.valueOf(securityCode.charAt(i));
            actor.attemptsTo(
                    Enter.theValue(character).into(ChangeFundPage.SECURITY_CODE_FIELD.of(String.valueOf(i + 1)))
            );
        }
    }

    public static EnterSecurityCodeInFields with(String securityCode) {
        return new EnterSecurityCodeInFields(securityCode);
    }
}