package tasks.resetPassword;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.ResetPasswordPage;

public class ClickLinkChoose implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(ClickLinkChoose.class);

    public static ClickLinkChoose now() {
        return Tasks.instrumented(ClickLinkChoose.class);
    }

    @Override
    @Step("Hacer clic en el enlace IMG_LINK_URL si existe")
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 10000; // 10 segundos
        boolean clicked = false;

        while (System.currentTimeMillis() < endTime && !clicked) {
            try {
                Thread.sleep(500); // Espera inicial de 500 milisegundos
                if (ResetPasswordPage.IMG_LINK_URL.resolveFor(actor).isVisible()) {
                    actor.attemptsTo(WaitUntil.the(ResetPasswordPage.IMG_LINK_URL, WebElementStateMatchers.isClickable()).forNoMoreThan(10).seconds(), Scroll.to(ResetPasswordPage.IMG_LINK_URL));
                    actor.attemptsTo(WaitUntil.the(ResetPasswordPage.IMG_LINK_URL, WebElementStateMatchers.isClickable()).forNoMoreThan(10).seconds(), Click.on(ResetPasswordPage.IMG_LINK_URL));
                    clicked = true;
                } else {
                    LOGGER.info("El enlace IMG_LINK_URL no está visible inicialmente.");
                }
            } catch (Exception e) {
                LOGGER.warn("Intento fallido de hacer clic en el enlace IMG_LINK_URL. Reintentando...", e);
                try {
                    Thread.sleep(500); // Espera medio segundo antes de reintentar
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("El hilo fue interrumpido", ie);
                }
            }
        }

        if (!clicked) {
            LOGGER.error("No se pudo hacer clic en el enlace IMG_LINK_URL después de 10 segundos.");
        }
    }
}