package tasks.resetPassword;


import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import tasks.login.InputUser;
import ui.CookiesPage;
import ui.ResetPasswordPage;

public class ButtonYesNotSession implements Task {

    private final String option;

    public ButtonYesNotSession(String option) {
        this.option = option;
    }

    public static Performable withData(String option) {
        return Tasks.instrumented(ButtonYesNotSession.class, option);
    }

    @Override
    @Step("Selecciona la opción {0} recoerdar sesión")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(Click.on(ResetPasswordPage.BTN_YES_NOT_OPTION.of(option)));

    }
}
