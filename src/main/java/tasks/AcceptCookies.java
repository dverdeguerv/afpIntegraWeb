package tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.CookiesPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AcceptCookies implements Task {
    // private static final Logger LOGGER = LoggerFactory.getLogger(AcceptCookies.class);

    @Override
    public <T extends Actor> void performAs(T actor) {
        //  LOGGER.info("El actor {} está aceptando las cookies", actor.getName());

        actor.attemptsTo(
                WaitUntil.the(CookiesPage.COOKIES_ACCEPT, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(CookiesPage.COOKIES_ACCEPT));
    }


}
