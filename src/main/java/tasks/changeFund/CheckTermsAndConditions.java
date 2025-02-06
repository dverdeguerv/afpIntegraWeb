package tasks.changeFund;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.ChangeFundPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CheckTermsAndConditions implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(CheckTermsAndConditions.class);

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ChangeFundPage.ACCEPT_TERMS_CHECKBOX, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(ChangeFundPage.ACCEPT_TERMS_CHECKBOX));
    }
}