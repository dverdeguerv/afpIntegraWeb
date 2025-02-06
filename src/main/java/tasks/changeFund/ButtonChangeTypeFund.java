package tasks.changeFund;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.DashboardPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ButtonChangeTypeFund implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(DashboardPage.CHANGE_YOUR_TYPE_FUND_BUTTON, isVisible()).forNoMoreThan(15).seconds(),
                WaitUntil.the(DashboardPage.CHANGE_YOUR_TYPE_FUND_BUTTON, isClickable()).forNoMoreThan(15).seconds(),
                Click.on(DashboardPage.CHANGE_YOUR_TYPE_FUND_BUTTON)
        );
    }

}