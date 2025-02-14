package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.LoginOutlookPage;
import ui.ResetPasswordPage;

public class ButtonNext implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(ButtonNext.class);

    @Override
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 15000; // 10 segundos
        boolean clicked = false;

        while (System.currentTimeMillis() < endTime && !clicked) {
            try {
                Thread.sleep(1000); // Espera medio segundo antes de reintentar
                if (LoginOutlookPage.NEXT_BUTTON.resolveFor(actor).isVisible()) {
                    actor.attemptsTo(
                            WaitUntil.the(LoginOutlookPage.NEXT_BUTTON, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                            Click.on(LoginOutlookPage.NEXT_BUTTON)
                    );
                    clicked = true;
                } else {
                    LOGGER.info("El botón Next no está visible inicialmente.");
                }
            } catch (Exception e) {
                LOGGER.warn("Intento fallido de hacer clic en el botón Next. Reintentando...", e);
                try {
                    Thread.sleep(500); // Espera medio segundo antes de reintentar
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("El hilo fue interrumpido", ie);
                }
            }
        }

        if (!clicked) {
            LOGGER.error("No se pudo hacer clic en el botón Next después de 10 segundos.");
        }
    }
}