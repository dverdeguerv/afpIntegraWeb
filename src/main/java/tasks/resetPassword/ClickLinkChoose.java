package tasks.resetPassword;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ResetPasswordPage;

public class ClickLinkChoose implements Task {


    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Scroll.to(ResetPasswordPage.IMG_LINK_URL));
        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.IMG_LINK_URL, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ResetPasswordPage.IMG_LINK_URL));
    }
}
