package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.ResetPasswordPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static ui.OutlookPage.SELECT_FIRST_EMAIL_1;
import static ui.OutlookPage.SELECT_FIRST_EMAIL_2;

public class SelectFirstEmail implements Task {

    // Método estático para instanciar la tarea
    public static SelectFirstEmail now() {
        return instrumented(SelectFirstEmail.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        // Esperar a que aparezcan los resultados y seleccionar el último correo
        actor.attemptsTo(
                Task.where("selecciona el último correo",
                        Check.whether(WebElementStateMatchers.isVisible().matches(SELECT_FIRST_EMAIL_1.resolveFor(actor)))
                                .andIfSo(Click.on(SELECT_FIRST_EMAIL_1))
                                .otherwise(
                                        WaitUntil.the(SELECT_FIRST_EMAIL_2, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                                        Check.whether(WebElementStateMatchers.isVisible().matches(SELECT_FIRST_EMAIL_2.resolveFor(actor)))
                                                .andIfSo(Click.on(SELECT_FIRST_EMAIL_2))
                                )
                )
        );

    }
}