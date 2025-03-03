package tasks.common;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnterText implements Task {

    private final Target target;
    private final String value;

    public EnterText(Target target, String value) {
        this.target = target;
        this.value = value;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Desplazarse al elemento
                Scroll.to(target),
                // Esperar hasta que el elemento sea visible
                WaitUntil.the(target, isVisible()).forNoMoreThan(15).seconds(),
                // Ingresar el valor en el elemento
                Enter.theValue(value).into(target)
        );
    }

    // Método estático para facilitar la creación de la tarea
    public static EnterText into(Target target, String value) {
        return new EnterText(target, value);
    }
}