package tasks.common;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ClickElement implements Task {

    private final Target target;
    private final boolean shouldScroll;
    private final String[] values;

    // Constructor que acepta un Target, un indicador de desplazamiento y un número variable de valores
    public ClickElement(Target target, boolean shouldScroll, String... values) {
        this.target = target;
        this.shouldScroll = shouldScroll;
        this.values = values;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Determinar el Target final basado en si se proporcionaron valores o no
        Target finalTarget = (values == null || values.length == 0) ? target : target.of(values);

        // Esperar hasta que el elemento sea visible y clickeable
        actor.attemptsTo(
                WaitUntil.the(finalTarget, isVisible()).forNoMoreThan(30).seconds(),
                WaitUntil.the(finalTarget, isClickable()).forNoMoreThan(30).seconds()
        );

        // Desplazarse al elemento si shouldScroll es verdadero
        if (shouldScroll) {
            actor.attemptsTo(Scroll.to(finalTarget));
        }

        // CLICK
        actor.attemptsTo(

                Click.on(finalTarget)
        );
    }

    // Método estático para facilitar la creación de la tarea
    public static ClickElement on(Target target, boolean shouldScroll, String... values) {
        return new ClickElement(target, shouldScroll, values);
    }
}