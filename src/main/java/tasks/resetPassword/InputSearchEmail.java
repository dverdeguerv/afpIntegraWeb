package tasks.resetPassword;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.OutlookPage;
import ui.ResetPasswordPage;

import static ui.OutlookPage.SELECT_FIRST_EMAIL_1;
import static ui.OutlookPage.TXT_SEARCH;

public class InputSearchEmail implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(InputSearchEmail.class);
    private final String enterSearchEmail;

    public InputSearchEmail(String enterSearchEmail) {
        this.enterSearchEmail = enterSearchEmail;
    }

    public static InputSearchEmail withData(String enterSearchEmail) {
        return new InputSearchEmail(enterSearchEmail);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 10000; // 10 segundos
        boolean entered = false;


        try {
            Thread.sleep(10000); // Espera fija de 10 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        actor.attemptsTo(
                Click.on(OutlookPage.ACCOUNT_1)
        );

    //    WaitUntil.the(TXT_SEARCH, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds();

        // Ingresar el texto de búsqueda y presionar Enter, luego esperar a que cargue la página
        actor.attemptsTo(
                Task.where("{0} ingresa el texto de búsqueda y espera a que cargue la página",
                        WaitUntil.the(TXT_SEARCH, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds(),
                        Enter.theValue(enterSearchEmail).into(TXT_SEARCH).thenHit(Keys.ENTER),
                        WaitUntil.the(SELECT_FIRST_EMAIL_1, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds()
                )
        );

//        while (System.currentTimeMillis() < endTime && !entered) {
//            try {
//
//                if (ResetPasswordPage.INP_SEARCH_TITLE.resolveFor(actor).isVisible()) {
//                    actor.attemptsTo(
//                            WaitUntil.the(ResetPasswordPage.INP_SEARCH_TITLE, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
//                            Enter.theValue(enterSearchEmail).into(ResetPasswordPage.INP_SEARCH_TITLE)
//                    );
//                    entered = true;
//                } else {
//                    LOGGER.info("El campo de entrada de búsqueda de correo no está visible inicialmente.");
//                }
//            } catch (Exception e) {
//                LOGGER.warn("Intento fallido de ingresar el correo de búsqueda. Reintentando...", e);
//                try {
//                    Thread.sleep(500); // Espera medio segundo antes de reintentar
//                } catch (InterruptedException ie) {
//                    Thread.currentThread().interrupt();
//                    LOGGER.error("El hilo fue interrumpido", ie);
//                }
//            }
//        }

        if (!entered) {
            LOGGER.error("No se pudo ingresar el correo de búsqueda después de 10 segundos.");
        }
    }
}