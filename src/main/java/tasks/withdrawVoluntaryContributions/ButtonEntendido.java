package tasks.withdrawVoluntaryContributions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.WithdrawVoluntaryContributionsPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ButtonEntendido implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(WithdrawVoluntaryContributionsPage.BUTTON_ENTENDIDO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(WithdrawVoluntaryContributionsPage.BUTTON_ENTENDIDO));

    }
}
