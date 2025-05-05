package tasks.outlook;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import tasks.common.SwitchToTab;
import tasks.common.WaitFor;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static ui.OutlookPage.*;
import static ui.OutlookPage.LBL_SECURITY_CODE;

public class SearchSecurityCode implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitFor.seconds(5),
                WaitUntil.the(WIDE_CONTENT, isVisible()).forNoMoreThan(30).seconds(),
                Scroll.to(WIDE_CONTENT)
        );

        actor.attemptsTo(

                // Esperar hasta que el elemento sea visible
                WaitFor.seconds(5),
                WaitUntil.the(LBL_SECURITY_CODE, isVisible()).forNoMoreThan(30).seconds(),
                // Desplazarse al elemento LBL_SECURITY_CODE
                Scroll.to(LBL_SECURITY_CODE)
        );

        //Obtener el codigo
        String securityCode = LBL_SECURITY_CODE.resolveFor(actor).getText();

        // Guardar el código de seguridad
        actor.remember("securityCode", securityCode);

        //Vuelve a la primera pestaña
        theActorInTheSpotlight().attemptsTo(SwitchToTab.to(0));
    }

    // Método estático para facilitar la creación de la tarea
    public static SearchSecurityCode on() {
        return new SearchSecurityCode();
    }
}
