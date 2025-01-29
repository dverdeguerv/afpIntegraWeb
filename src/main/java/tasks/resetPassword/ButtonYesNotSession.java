package tasks.resetPassword;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.ResetPasswordPage;

public class ButtonYesNotSession implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(ButtonYesNotSession.class);
    private final String option;

    public ButtonYesNotSession(String option) {
        this.option = option;
    }

    public static Performable withData(String option) {
        return Tasks.instrumented(ButtonYesNotSession.class, option);
    }

    @Override
    @Step("Selecciona la opción {0} recordar sesión")
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 10000; // 10 segundos
        boolean clicked = false;

        while (System.currentTimeMillis() < endTime && !clicked) {
            try {
                if (ResetPasswordPage.BTN_YES_NOT_OPTION.of(option).resolveFor(actor).isVisible()) {
                    actor.attemptsTo(
                            WaitUntil.the(ResetPasswordPage.BTN_YES_NOT_OPTION.of(option), WebElementStateMatchers.isClickable()).forNoMoreThan(10).seconds(),
                            Click.on(ResetPasswordPage.BTN_YES_NOT_OPTION.of(option))
                    );
                    clicked = true;
                } else {
                    LOGGER.info("La opción {} no está visible inicialmente.", option);
                }
            } catch (Exception e) {
                LOGGER.warn("Intento fallido de hacer clic en la opción {}. Reintentando...", option, e);
                try {
                    Thread.sleep(500); // Espera medio segundo antes de reintentar
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("El hilo fue interrumpido", ie);
                }
            }
        }

        if (!clicked) {
            LOGGER.error("No se pudo hacer clic en la opción {} después de 10 segundos.", option);
        }
    }
}