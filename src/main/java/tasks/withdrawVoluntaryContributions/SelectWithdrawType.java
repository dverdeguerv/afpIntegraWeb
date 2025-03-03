package tasks.withdrawVoluntaryContributions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.WithdrawVoluntaryContributionsPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SelectWithdrawType implements Task {

    private final String option;

    public SelectWithdrawType(String option) {
        this.option = option;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Esperar hasta que el botón sea visible
                WaitUntil.the(WithdrawVoluntaryContributionsPage.CHKBUTTON_WITHDRAWTYPE.of(option), isVisible()).forNoMoreThan(15).seconds(),
                // Hacer clic en el botón
                Click.on(WithdrawVoluntaryContributionsPage.CHKBUTTON_WITHDRAWTYPE.of(option))
        );
    }

    // Método estático para facilitar la creación de la tarea
    public static SelectWithdrawType click(String option) {
        return new SelectWithdrawType(option);
    }
}