package tasks;



import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.CookiesPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class InputUser implements Task {
    private final String enterUser;

    public InputUser(String enterUser) {
        this.enterUser = enterUser;
    }


    public static Performable withData(String enterUser) {
        return Tasks.instrumented(InputUser.class, enterUser);
    }

    @Override
    @Step("{0} ingresa usuario")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CookiesPage.USERNAME_FIELD, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(enterUser).into(CookiesPage.USERNAME_FIELD));

    }
}
