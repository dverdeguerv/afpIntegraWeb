package tasks.login;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.CookiesPage;

public class InputUser implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(InputUser.class);
    private final String enterUser;

    public InputUser(String enterUser) {
        this.enterUser = enterUser;
    }

    public static Performable withData(String enterUser) {
        return Tasks.instrumented(InputUser.class, enterUser);
    }

    @Override
    @Step("{0} ingresa usuario")
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 10000; // 10 segundos
        boolean entered = false;

        while (System.currentTimeMillis() < endTime && !entered) {
            try {

                if (CookiesPage.USERNAME_FIELD.resolveFor(actor).isVisible()) {
                    actor.attemptsTo(
                            WaitUntil.the(CookiesPage.USERNAME_FIELD, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                            Enter.theValue(enterUser).into(CookiesPage.USERNAME_FIELD)
                    );
                    entered = true;
                } else {
                    LOGGER.info("El campo de entrada de usuario no está visible inicialmente.");
                }
            } catch (Exception e) {
                LOGGER.warn("Intento fallido de ingresar el usuario. Reintentando...", e);
                try {
                    Thread.sleep(500); // Espera medio segundo antes de reintentar
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("El hilo fue interrumpido", ie);
                }
            }
        }

        if (!entered) {
            LOGGER.error("No se pudo ingresar el usuario después de 10 segundos.");
        }
    }
}