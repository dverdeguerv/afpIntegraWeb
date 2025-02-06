package tasks.changeFund;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.ValueOf;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ChangeFundPage;
import ui.CookiesPage;
import ui.ResetPasswordPage;

public class SelectTypeFundAndFund implements Task {

    private final String typeFund;
    private final String fund;

    public SelectTypeFundAndFund(String typeFund, String fund) {
        this.typeFund = typeFund;
        this.fund = fund;
    }

    public static SelectTypeFundAndFund withData(String typeFund, String fund) {
        return new SelectTypeFundAndFund(typeFund,fund);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        if (fund == null || fund.isEmpty()) {
            return; // No hace nada si el parámetro está vacío
        }

        Target a = ChangeFundPage.TYPE_FUND_AND_FUND_RADIOBUTTON.of(typeFund, fund);
        actor.attemptsTo(
                WaitUntil.the(a, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                Click.on(a));
    }
}
