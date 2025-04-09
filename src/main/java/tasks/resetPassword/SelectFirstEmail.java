package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.ResetPasswordPage;

import static ui.OutlookPage.SELECT_FIRST_EMAIL_1;
import static ui.OutlookPage.SELECT_FIRST_EMAIL_2;

public class SelectFirstEmail implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(SelectFirstEmail.class);

    @Override
    public <T extends Actor> void performAs(T actor) {

        // Esperar a que aparezcan los resultados y seleccionar el último correo
        actor.attemptsTo(
                Task.where("selecciona el último correo",
                        Check.whether(WebElementStateMatchers.isVisible().matches(SELECT_FIRST_EMAIL_1.resolveFor(actor)))
                                .andIfSo(Click.on(SELECT_FIRST_EMAIL_1))
                                .otherwise(
                                        WaitUntil.the(SELECT_FIRST_EMAIL_2, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                                        Check.whether(WebElementStateMatchers.isVisible().matches(SELECT_FIRST_EMAIL_2.resolveFor(actor)))
                                                .andIfSo(Click.on(SELECT_FIRST_EMAIL_2))
                                )
                )
        );

//        long endTime = System.currentTimeMillis() + 15000; // 15 segundos
//        boolean clicked = false;
//
//        while (System.currentTimeMillis() < endTime && !clicked) {
//            try {
//                Thread.sleep(500); // Espera inicial de 500 milisegundos
//                if (ResetPasswordPage.SELECT_FIRST_EMAIL.of(String.valueOf(2)).resolveFor(actor).isVisible()) {
//                    actor.attemptsTo(WaitUntil.the(ResetPasswordPage.SELECT_FIRST_EMAIL.of(String.valueOf(2)), WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(), Click.on(ResetPasswordPage.SELECT_FIRST_EMAIL.of(String.valueOf(2))));
//                    clicked = true;
//                } else {
//                    actor.attemptsTo(WaitUntil.the(ResetPasswordPage.SELECT_FIRST_EMAIL.of(String.valueOf(1)), WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(), Click.on(ResetPasswordPage.SELECT_FIRST_EMAIL.of(String.valueOf(1))));
//                    clicked = true;
//                }
//            } catch (Exception e) {
//                LOGGER.warn("Intento fallido de hacer clic en el primer correo electrónico. Reintentando...", e);
//                try {
//                    Thread.sleep(500); // Espera medio segundo antes de reintentar
//                } catch (InterruptedException ie) {
//                    Thread.currentThread().interrupt();
//                    LOGGER.error("El hilo fue interrumpido", ie);
//                }
//            }
//        }
//
//        if (!clicked) {
//            LOGGER.error("No se pudo hacer clic en el primer correo electrónico después de 15 segundos.");
//        }
    }
}