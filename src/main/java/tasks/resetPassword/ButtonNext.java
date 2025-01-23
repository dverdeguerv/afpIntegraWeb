package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ResetPasswordPage;


public class ButtonNext implements Task {

    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.NEXT_BUTTON, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                WaitUntil.the(ResetPasswordPage.NEXT_BUTTON, WebElementStateMatchers.isClickable()).forNoMoreThan(10).seconds(),
                Click.on(ResetPasswordPage.NEXT_BUTTON)
                );

    }
}