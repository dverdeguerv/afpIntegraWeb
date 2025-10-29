package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ElementContainsText implements Question<Boolean> {

    private static final Logger LOGGER = LoggerFactory.getLogger(ElementContainsText.class);
    private static final int DEFAULT_TIMEOUT_SECONDS = 15;

    private final Target target;
    private final String expectedText;
    private final int timeoutInSeconds;

    @Override
    public Boolean answeredBy(Actor actor) {

        try {
            actor.attemptsTo(
                    WaitUntil.the(target, WebElementStateMatchers.isVisible())
                            .forNoMoreThan(timeoutInSeconds).seconds(),
                    Scroll.to(target)
            );

            String actualText = target.resolveFor(actor).getText();
            actualText = actualText == null ? "" : actualText.trim();

            boolean result = actualText.contains(expectedText);

            if (!result) {
                LOGGER.warn("El texto del elemento no contiene el esperado. actual='{}' | esperado='{}'",
                        actualText, expectedText);
            } else {
                LOGGER.debug("OK: actual contiene el esperado ('{}')", expectedText);
            }

            return result;

        } catch (Exception e) {
            LOGGER.error("Error al verificar texto en '{}': {}", target.getName(), e.getMessage(), e);
            return false;
        }


    }

    private ElementContainsText(Target target, String expectedText, int timeoutInSeconds) {
        this.target = target;
        this.expectedText = expectedText;
        this.timeoutInSeconds = timeoutInSeconds;
    }

    public static ElementContainsText contains(Target target, String expectedText, int timeoutSeconds) {
        return new ElementContainsText(target, expectedText, timeoutSeconds);
    }
}
