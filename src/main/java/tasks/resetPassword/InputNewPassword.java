package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.ResetPasswordPage;

public class InputNewPassword implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(InputNewPassword.class);
    private final String enterNewPassword;

    public InputNewPassword(String enterNewPassword) {
        this.enterNewPassword = enterNewPassword;
    }

    public static InputNewPassword withData(String enterNewPassword) {
        return new InputNewPassword(enterNewPassword);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 10000; // 10 segundos
        boolean entered = false;

        while (System.currentTimeMillis() < endTime && !entered) {
            try {
                if (ResetPasswordPage.INP_NEW_PASSWORD.resolveFor(actor).isVisible()) {
                    actor.attemptsTo(
                            WaitUntil.the(ResetPasswordPage.INP_NEW_PASSWORD, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                            Enter.theValue(enterNewPassword).into(ResetPasswordPage.INP_NEW_PASSWORD)
                    );
                    entered = true;
                } else {
                    LOGGER.info("El campo de entrada de nueva contraseña no está visible inicialmente.");
                }
            } catch (Exception e) {
                LOGGER.warn("Intento fallido de ingresar la nueva contraseña. Reintentando...", e);
                try {
                    Thread.sleep(500); // Espera medio segundo antes de reintentar
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("El hilo fue interrumpido", ie);
                }
            }
        }

        if (!entered) {
            LOGGER.error("No se pudo ingresar la nueva contraseña después de 10 segundos.");
        }
    }
}