package tasks.changeFund;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.ChangeFundPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ButtonValidateCode implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(ButtonValidateCode.class);

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ChangeFundPage.VALIDATE_CODE_BUTTON, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(ChangeFundPage.VALIDATE_CODE_BUTTON)
        );
    }
}
