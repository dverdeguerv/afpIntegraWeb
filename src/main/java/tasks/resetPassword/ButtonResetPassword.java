package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.ResetPasswordPage;

public class ButtonResetPassword implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(ButtonResetPassword.class);

    @Override
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 10000; // 10 segundos
        boolean clicked = false;

        while (System.currentTimeMillis() < endTime && !clicked) {
            try {
                if (ResetPasswordPage.BTN_RECOVER_PASSWORD.resolveFor(actor).isVisible()) {
                    actor.attemptsTo(
                            WaitUntil.the(ResetPasswordPage.BTN_RECOVER_PASSWORD, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                            Click.on(ResetPasswordPage.BTN_RECOVER_PASSWORD)
                    );
                    clicked = true;
                } else {
                    LOGGER.info("El botón Recover Password no está visible inicialmente.");
                }
            } catch (Exception e) {
                LOGGER.warn("Intento fallido de hacer clic en el botón Recover Password. Reintentando...", e);
                try {
                    Thread.sleep(500); // Espera medio segundo antes de reintentar
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("El hilo fue interrumpido", ie);
                }
            }
        }

        if (!clicked) {
            LOGGER.error("No se pudo hacer clic en el botón Recover Password después de 10 segundos.");
        }
    }

    public static ButtonResetPassword click() {
        return new ButtonResetPassword();
    }
}