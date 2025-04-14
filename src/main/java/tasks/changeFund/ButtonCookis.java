package tasks.changeFund;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.waits.WaitUntil;
import tasks.dashboard.CloseModalPresent;
import ui.ChangeFundPage;
import ui.CookiesPage;
import ui.DashboardPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ButtonCookis implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Verifica si el botón de aceptar cookies es visible
                Check.whether(CookiesPage.COOKIES_ACCEPT.resolveFor(actor).isVisible())
                        .andIfSo(
                                Scroll.to(CookiesPage.COOKIES_ACCEPT),
                                Click.on(CookiesPage.COOKIES_ACCEPT)
                        )
        );
    }

    // Metodo estático para facilitar la creación de la tarea
    public static ButtonCookis close() {
        return new ButtonCookis();
    }
}