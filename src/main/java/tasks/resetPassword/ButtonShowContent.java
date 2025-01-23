package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ResetPasswordPage;


public class ButtonShowContent implements Task {

    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.BTN_SHOW_CONTENT, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ResetPasswordPage.BTN_SHOW_CONTENT)
                );

    }
}