package tasks.resetPassword;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import ui.ResetPasswordPage;


public class ButtonShowContent implements Task {

    public static ButtonShowContent now() {
        return Tasks.instrumented(ButtonShowContent.class);
    }

    @Override
    @Step("Hacer clic en el botón Show Content si existe")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Check.whether(ResetPasswordPage.BTN_SHOW_CONTENT.resolveFor(actor).isVisible())
                        .andIfSo(
                                WaitUntil.the(ResetPasswordPage.BTN_SHOW_CONTENT, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                                Click.on(ResetPasswordPage.BTN_SHOW_CONTENT)
                        )
        );
    }
}