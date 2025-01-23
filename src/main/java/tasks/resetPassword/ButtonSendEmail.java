package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ResetPasswordPage;

public class ButtonSendEmail implements Task {
    private final String clickSendEMail;

    public ButtonSendEmail(String clickSendEMail) {
        this.clickSendEMail = clickSendEMail;
    }

    public static ButtonSendEmail withData(String clickSendEMail) {
        return new ButtonSendEmail(clickSendEMail);
    }

    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.BTN_SEND_EMAIL.of(clickSendEMail), WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                WaitUntil.the(ResetPasswordPage.BTN_SEND_EMAIL.of(clickSendEMail), WebElementStateMatchers.isClickable()).forNoMoreThan(10).seconds(),
                Scroll.to(ResetPasswordPage.BTN_SEND_EMAIL.of(clickSendEMail)),
                Click.on(ResetPasswordPage.BTN_SEND_EMAIL.of(clickSendEMail))
        );
    }
}