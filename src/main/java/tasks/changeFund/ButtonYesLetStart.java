package tasks.changeFund;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ChangeFundPage;
import ui.DashboardPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ButtonYesLetStart implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(ChangeFundPage.YES_LETS_START_BUTTON, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(ChangeFundPage.YES_LETS_START_BUTTON));
    }

}
