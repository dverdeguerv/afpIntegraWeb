package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ElementVisible implements Question<Boolean> {

    private static final Logger LOGGER = LoggerFactory.getLogger(ElementVisible.class);
    private final Target target;
    private final String[] values;
    private static final int TIMEOUT_IN_SECONDS = 15;

    public ElementVisible(Target target, String... values) {
        this.target = target;
        this.values = values;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            // Determinar el Target final basado en si se proporcionaron valores o no
            Target finalTarget = (values == null || values.length == 0) ? target : target.of(values);

            actor.attemptsTo(
                    // Desplazarse al elemento
                    Scroll.to(finalTarget),
                    // Esperar hasta que el elemento sea visible
                    WaitUntil.the(finalTarget, WebElementStateMatchers.isVisible()).forNoMoreThan(TIMEOUT_IN_SECONDS).seconds()
            );
            return finalTarget.resolveFor(actor).isVisible();
        } catch (Exception e) {
            LOGGER.error("Error while waiting for element to be visible: {}", e.getMessage());
            return false;
        }
    }

    public static ElementVisible isVisible(Target target, String... values) {
        return new ElementVisible(target, values);
    }
}