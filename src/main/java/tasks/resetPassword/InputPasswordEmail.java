package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.ResetPasswordPage;

public class InputPasswordEmail implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(InputPasswordEmail.class);
    private final String enterPasswordEmail;

    public InputPasswordEmail(String enterPasswordEmail) {
        this.enterPasswordEmail = enterPasswordEmail;
    }

    public static InputPasswordEmail withData(String enterPasswordEmail) {
        return new InputPasswordEmail(enterPasswordEmail);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 10000; // 10 segundos
        boolean entered = false;

        while (System.currentTimeMillis() < endTime && !entered) {
            try {
                if (ResetPasswordPage.INP_PASSWORD_USER.resolveFor(actor).isVisible()) {
                    actor.attemptsTo(
                            WaitUntil.the(ResetPasswordPage.INP_PASSWORD_USER, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                            Enter.theValue(enterPasswordEmail).into(ResetPasswordPage.INP_PASSWORD_USER)
                    );
                    entered = true;
                } else {
                    LOGGER.info("El campo de entrada de contraseña no está visible inicialmente.");
                }
            } catch (Exception e) {
                LOGGER.warn("Intento fallido de ingresar la contraseña. Reintentando...", e);
                try {
                    Thread.sleep(500); // Espera medio segundo antes de reintentar
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("El hilo fue interrumpido", ie);
                }
            }
        }

        if (!entered) {
            LOGGER.error("No se pudo ingresar la contraseña después de 10 segundos.");
        }
    }
}