package tasks.login;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.CookiesPage;

public class SelectDocumentType implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(SelectDocumentType.class);
    private final String documentType;

    public SelectDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public static SelectDocumentType withData(String documentType) {
        return new SelectDocumentType(documentType);
    }

    @Override
    @Step("{0} selecciona el tipo de documento #documentType")
    public <T extends Actor> void performAs(T actor) {
        long endTime = System.currentTimeMillis() + 10000; // 10 segundos
        boolean clicked = false;

        while (System.currentTimeMillis() < endTime && !clicked) {
            try {
                Thread.sleep(500); // Espera inicial de 500 milisegundos
                if (CookiesPage.DOCUMENT_TYPE_DROPDOWN.resolveFor(actor).isVisible()) {
                    actor.attemptsTo(
                            WaitUntil.the(CookiesPage.DOCUMENT_TYPE_DROPDOWN, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                            Click.on(CookiesPage.DOCUMENT_TYPE_DROPDOWN)
                    );
                    clicked = true;
                } else {
                    LOGGER.info("El menú desplegable de tipo de documento no está visible inicialmente.");
                }
            } catch (Exception e) {
                LOGGER.warn("Intento fallido de hacer clic en el menú desplegable de tipo de documento. Reintentando...", e);
                try {
                    Thread.sleep(500); // Espera medio segundo antes de reintentar
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("El hilo fue interrumpido", ie);
                }
            }
        }

        if (!clicked) {
            LOGGER.error("No se pudo hacer clic en el menú desplegable de tipo de documento después de 10 segundos.");
            return;
        }

        // Paso 2: Selecciona la opción del DropDown
        actor.attemptsTo(
                WaitUntil.the(CookiesPage.CLICK_OPTION_TYPE_DROPDOWN.of(documentType), WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds(),
                WaitUntil.the(CookiesPage.CLICK_OPTION_TYPE_DROPDOWN.of(documentType), WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                Click.on(CookiesPage.CLICK_OPTION_TYPE_DROPDOWN.of(documentType))
        );
    }
}