package tasks.dashboard;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ChangeFundPage;
import ui.DashboardPage;
import ui.OutlookPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;


public class ButtonModal  implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Esperar hasta que el botón sea visible
                WaitUntil.the(DashboardPage.MODAL_BUTTON, isVisible()).forNoMoreThan(15).seconds(),
                // Hacer clic en el botón
                Click.on(DashboardPage.MODAL_BUTTON)
        );
    }

    // Método estático para facilitar la creación de la tarea
    public static ButtonModal click() {
        return new ButtonModal();
    }
}