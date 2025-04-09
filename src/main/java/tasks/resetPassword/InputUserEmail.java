package tasks.resetPassword;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.LoginOutlookPage;

public class InputUserEmail implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(InputUserEmail.class);
    private final String enterUserEmail;

    public InputUserEmail(String enterUserEmail) {
        this.enterUserEmail = enterUserEmail;
    }

    public static Performable withData(String enterUserEmail) {
        return Tasks.instrumented(InputUserEmail.class, enterUserEmail);
    }

    @Override
    @Step("{0} ingresa usuario email")
    public <T extends Actor> void performAs(T actor) {

        // Iniciar sesión en Outlook
        actor.attemptsTo(
                Task.where("{0} inicia sesión en Outlook",
                        WaitUntil.the(LoginOutlookPage.INP_EMAIL_USER, WebElementStateMatchers.isVisible()).forNoMoreThan(20).seconds(),
                        Enter.theValue(enterUserEmail).into(LoginOutlookPage.INP_EMAIL_USER),
                        Click.on(LoginOutlookPage.NEXT_BUTTON)
//                        WaitUntil.the(LoginOutlookPage.INP_PASSWORD_USER, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
//                        Enter.theValue(password).into(LoginOutlookPage.INP_PASSWORD_USER),
//                        Click.on(LoginOutlookPage.NEXT_BUTTON),
//                        WaitUntil.the(LoginOutlookPage.BTN_YES_NOT_OPTION.of("Sí"), WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
//                        Click.on(LoginOutlookPage.BTN_YES_NOT_OPTION.of("Sí"))
                )
        );


        long endTime = System.currentTimeMillis() + 10000; // 10 segundos
        boolean entered = false;


        try {
            Thread.sleep(5000); // Espera fija de 10 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

//
//        while (System.currentTimeMillis() < endTime && !entered) {
//            try {
//                if (LoginOutlookPage.INP_EMAIL_USER.resolveFor(actor).isVisible()) {
//                    actor.attemptsTo(
//                            WaitUntil.the(LoginOutlookPage.INP_EMAIL_USER, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
//                            Enter.theValue(enterUserEmail).into(LoginOutlookPage.INP_EMAIL_USER)
//                    );
//                    entered = true;
//                } else {
//                    LOGGER.info("El campo de entrada de correo de usuario no está visible inicialmente.");
//                }
//            } catch (Exception e) {
//                LOGGER.warn("Intento fallido de ingresar el correo de usuario. Reintentando...", e);
//                try {
//                    Thread.sleep(500); // Espera medio segundo antes de reintentar
//                } catch (InterruptedException ie) {
//                    Thread.currentThread().interrupt();
//                    LOGGER.error("El hilo fue interrumpido", ie);
//                }
//            }
//        }
//
//        if (!entered) {
//            LOGGER.error("No se pudo ingresar el correo de usuario después de 10 segundos.");
//        }
    }
}