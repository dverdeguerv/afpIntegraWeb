package tasks.resetPassword;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.ResetPasswordPage;

public class ButtonShowContent implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(ButtonShowContent.class);

    public static ButtonShowContent now() {
        return Tasks.instrumented(ButtonShowContent.class);
    }

    @Override
    @Step("Hacer clic en el botón Show Content si existe")
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 10000; // 10 segundos
        boolean clicked = false;

        while (System.currentTimeMillis() < endTime && !clicked) {
            try {
                Thread.sleep(2000); // Espera inicial de 2000 milisegundos
                if (ResetPasswordPage.BTN_SHOW_CONTENT.resolveFor(actor).isVisible()) {
                    actor.attemptsTo(
                            WaitUntil.the(ResetPasswordPage.BTN_SHOW_CONTENT, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                            Click.on(ResetPasswordPage.BTN_SHOW_CONTENT)
                    );
                    clicked = true;
                } else {
                    LOGGER.info("El botón Show Content no está visible inicialmente.");
                }
            } catch (Exception e) {
                LOGGER.warn("Intento fallido de hacer clic en el botón Show Content. Reintentando...", e);
                try {
                    Thread.sleep(500); // Espera medio segundo antes de reintentar
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("El hilo fue interrumpido", ie);
                }
            }
        }

        if (!clicked) {
            LOGGER.error("No se pudo hacer clic en el botón Show Content después de 15 segundos.");
        }
    }
}