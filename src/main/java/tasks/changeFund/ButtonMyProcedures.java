package tasks.changeFund;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.CookiesPage;
import ui.DashboardPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ButtonMyProcedures implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(DashboardPage.MY_PROCEDURES_BUTTON, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(DashboardPage.MY_PROCEDURES_BUTTON));
    }

}
