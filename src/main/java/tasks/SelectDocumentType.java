package tasks;


import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.CookiesPage;

public class SelectDocumentType implements Task {
    private final String documentType;
    // private static final Logger LOGGER = LoggerFactory.getLogger(SelectDocumentType.class);

    public SelectDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public static SelectDocumentType withData(String documentType) {
        return new SelectDocumentType(documentType);
    }
//    public static Performable withData(String documentType) {
//        return instrumented(SelectDocumentType.class, documentType);
//    }

    @Override
    @Step("{0} selecciona el tipo de documento #documentType")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CookiesPage.DOCUMENT_TYPE_DROPDOWN, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Click.on(CookiesPage.DOCUMENT_TYPE_DROPDOWN));

        // Paso 2: Selecciona la opción del DropDown
        actor.attemptsTo(Click.on(CookiesPage.CLICK_OPTION_TYPE_DROPDOWN.of(documentType)));
    }
}