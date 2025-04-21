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

public class ButtonCambiarFondo implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(ButtonCambiarFondo.class);

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(ChangeFundPage.BUTTON_CAMBIAR_FONDO),
                WaitUntil.the(ChangeFundPage.BUTTON_CAMBIAR_FONDO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(ChangeFundPage.BUTTON_CAMBIAR_FONDO)
        );
    }
}
