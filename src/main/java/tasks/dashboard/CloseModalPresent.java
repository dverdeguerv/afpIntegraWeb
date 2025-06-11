package tasks.dashboard;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.conditions.Check;
import tasks.common.WaitFor;
import ui.DashboardPage;

public class CloseModalPresent implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitFor.seconds(2),
                Check.whether(DashboardPage.MODAL_BUTTON.resolveFor(actor).isVisible())
                        .andIfSo(
                                Scroll.to(DashboardPage.MODAL_BUTTON),
                                Click.on(DashboardPage.MODAL_BUTTON)
                        )
        );
    }

    // Método estático para facilitar la creación de la tarea
    public static CloseModalPresent close() {
        return new CloseModalPresent();
    }
}
