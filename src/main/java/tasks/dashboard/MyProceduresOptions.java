package tasks.dashboard;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.DashboardPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class MyProceduresOptions implements Task {

    private final String option;

    public MyProceduresOptions(String option) {
        this.option = option;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Esperar hasta que el botón sea visible
                WaitUntil.the(DashboardPage.MY_PROCEDURES_OPTIONS_BUTTON.of(option), isVisible()).forNoMoreThan(15).seconds(),
                // Hacer clic en el botón
                Click.on(DashboardPage.MY_PROCEDURES_OPTIONS_BUTTON.of(option))
        );
    }

    // Método estático para facilitar la creación de la tarea
    public static MyProceduresOptions click(String option) {
        return new MyProceduresOptions(option);
    }
}