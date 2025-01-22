package tasks.resetPassword;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ResetPasswordPage;

public class ButtonResetPassword implements Task {


    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.BTN_RECOVER_PASSWORD, WebElementStateMatchers.isVisible()).forNoMoreThan(20).seconds(),
                Click.on(ResetPasswordPage.BTN_RECOVER_PASSWORD));
    }
}
