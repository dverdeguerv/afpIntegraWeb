package tasks.resetPassword;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ResetPasswordPage;

public class InputSearchEmail implements Task {
    private final String enterSearchEmail;

    public InputSearchEmail(String enterSearchEmail) {
        this.enterSearchEmail = enterSearchEmail;
    }

    public static InputSearchEmail withData(String enterSearchEmail) {
        return new InputSearchEmail(enterSearchEmail);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.INP_SEARCH_TITLE, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(enterSearchEmail).into(ResetPasswordPage.INP_SEARCH_TITLE));
    }
}
