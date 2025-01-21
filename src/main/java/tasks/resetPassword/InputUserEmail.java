package tasks.resetPassword;



import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.CookiesPage;
import ui.ResetPasswordPage;

public class InputUserEmail implements Task {
    private final String enterUserEmail;

    public InputUserEmail(String enterUserEmail) {
        this.enterUserEmail = enterUserEmail;
    }


    public static Performable withData(String enterUserEmail) {
        return Tasks.instrumented(InputUserEmail.class, enterUserEmail);
    }

    @Override
    @Step("{0} ingresa usuario email")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.INP_EMAIL_USER, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(enterUserEmail).into(ResetPasswordPage.INP_EMAIL_USER));

    }
}
