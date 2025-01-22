package tasks.resetPassword;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ResetPasswordPage;

public class InputNewPassword implements Task {
    private final String enterNewPassword;

    public InputNewPassword(String enterNewPassword) {
        this.enterNewPassword = enterNewPassword;
    }

    public static InputNewPassword withData(String enterNewPassword) {
        return new InputNewPassword(enterNewPassword);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.INP_NEW_PASSWORD, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(enterNewPassword).into(ResetPasswordPage.INP_NEW_PASSWORD));
    }
}
