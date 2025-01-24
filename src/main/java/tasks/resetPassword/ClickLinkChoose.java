package tasks.resetPassword;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.ResetPasswordPage;

public class ClickLinkChoose implements Task {

//ResetPasswordPage.BTN_SHOW_CONTENT
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(ResetPasswordPage.IMG_LINK_URL, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                // Verifica si el botón "Mostrar contenido" está presente y haz clic en él si es necesario
                Check.whether(WebElementStateMatchers.isVisible().matches(ResetPasswordPage.BTN_SHOW_CONTENT))
                        .andIfSo(
                                Click.on(ResetPasswordPage.BTN_SHOW_CONTENT),
                                WaitUntil.the(ResetPasswordPage.IMG_LINK_URL, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds()
                        ),
                Scroll.to(ResetPasswordPage.IMG_LINK_URL),
                Click.on(ResetPasswordPage.IMG_LINK_URL)
        );
    }
}
