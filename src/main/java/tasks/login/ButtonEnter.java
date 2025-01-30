package tasks.login;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.CookiesPage;

public class ButtonEnter implements Task {


    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CookiesPage.LOGIN_BUTTON, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds(),
                Click.on(CookiesPage.LOGIN_BUTTON));
    }
}
