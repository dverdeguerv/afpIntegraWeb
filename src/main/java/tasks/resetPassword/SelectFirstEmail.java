package tasks.resetPassword;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Hit;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;
import ui.ResetPasswordPage;

public class SelectFirstEmail implements Task {


    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.SELECT_FIRST_EMAIL, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ResetPasswordPage.SELECT_FIRST_EMAIL),
                Hit.the(Keys.ESCAPE).into(ResetPasswordPage.SELECT_FIRST_EMAIL),
                Click.on(ResetPasswordPage.SELECT_FIRST_EMAIL),
                Hit.the(Keys.ESCAPE).into(ResetPasswordPage.SELECT_FIRST_EMAIL),
                Click.on(ResetPasswordPage.SELECT_FIRST_EMAIL)
        );
    }
}
