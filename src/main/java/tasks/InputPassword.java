package tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.CookiesPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class InputPassword implements Task {
    private final String enterPassword;

    public InputPassword(String enterPassword) {
        this.enterPassword = enterPassword;
    }

    public static InputPassword withData(String enterPassword) {
        return new InputPassword(enterPassword);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CookiesPage.PASSWORD_FIELD, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(enterPassword).into(CookiesPage.PASSWORD_FIELD));
    }
}
