package tasks.withdrawVoluntaryContributions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.WithdrawVoluntaryContributionsPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class InputAmountWithdraw implements Task {

    private final String amount;

    public InputAmountWithdraw(String amount) {
        this.amount = amount;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Esperar hasta que el campo de entrada sea visible
                WaitUntil.the(WithdrawVoluntaryContributionsPage.AMOUNT_WITHDRAWTYPE, isVisible()).forNoMoreThan(15).seconds(),
                // Ingresar el valor en el campo de entrada
                Enter.theValue(amount).into(WithdrawVoluntaryContributionsPage.AMOUNT_WITHDRAWTYPE)
        );
    }

    // Método estático para facilitar la creación de la tarea
    public static InputAmountWithdraw withAmount(String amount) {
        return new InputAmountWithdraw(amount);
    }
}