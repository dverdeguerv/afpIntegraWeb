package tasks.resetPassword;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.CookiesPage;
import ui.ResetPasswordPage;

public class InputPasswordEmail implements Task {
    private final String enterPasswordEmalil;

    public InputPasswordEmail(String enterPasswordEmalil) {
        this.enterPasswordEmalil = enterPasswordEmalil;
    }

    public static InputPasswordEmail withData(String enterPasswordEmalil) {
        return new InputPasswordEmail(enterPasswordEmalil);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.INP_PASSWORD_USER, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(enterPasswordEmalil).into(ResetPasswordPage.INP_PASSWORD_USER));
    }
}
