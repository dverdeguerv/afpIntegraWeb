package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.LoginOutlookPage;
import ui.ResetPasswordPage;

public class ButtonSendEmail implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(ButtonSendEmail.class);
    private final String clickSendEMail;

    public ButtonSendEmail(String clickSendEMail) {
        this.clickSendEMail = clickSendEMail;
    }

    public static ButtonSendEmail withData(String clickSendEMail) {
        return new ButtonSendEmail(clickSendEMail);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 15000; // 10 segundos
        boolean clicked = false;

        while (System.currentTimeMillis() < endTime && !clicked) {
            try {
                Thread.sleep(1000); // Espera medio segundo antes de reintentar
                if (LoginOutlookPage.BTN_SEND_EMAIL.of(clickSendEMail).resolveFor(actor).isVisible()) {
                    actor.attemptsTo(
                            WaitUntil.the(LoginOutlookPage.BTN_SEND_EMAIL.of(clickSendEMail), WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                            Scroll.to(LoginOutlookPage.BTN_SEND_EMAIL.of(clickSendEMail)),
                            Click.on(LoginOutlookPage.BTN_SEND_EMAIL.of(clickSendEMail))
                    );
                    clicked = true;
                } else {
                    LOGGER.info("El botón Send Email no está visible inicialmente.");
                }
            } catch (Exception e) {
                LOGGER.warn("Intento fallido de hacer clic en el botón Send Email. Reintentando...", e);
                try {
                    Thread.sleep(500); // Espera medio segundo antes de reintentar
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("El hilo fue interrumpido", ie);
                }
            }
        }

        if (!clicked) {
            LOGGER.error("No se pudo hacer clic en el botón Send Email después de 10 segundos.");
        }
    }
}