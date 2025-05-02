package tasks.outlook;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import tasks.common.ClickElement;
import tasks.common.EnterText;
import tasks.common.WaitFor;
import tasks.resetPassword.SelectFirstEmail;
import ui.LoginOutlookPage;
import ui.OutlookPage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static ui.OutlookPage.*;
import static ui.OutlookPage.LBL_SECURITY_CODE;

public class SearchSecurityCode implements Task {

    private final String asunto;

    public SearchSecurityCode(String asunto) {
        this.asunto = asunto;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
/*
        actor.attemptsTo(
                Task.where("{0} inicia sesión en Outlook",
                        // Desplazarse al botón
                        Scroll.to(OutlookPage.BUTTON_SPAM),
                        // Esperar hasta que el botón sea visible
                        WaitUntil.the(OutlookPage.BUTTON_SPAM, isVisible()).forNoMoreThan(15).seconds(),
                        // Hacer clic en el botón
                        Click.on(OutlookPage.BUTTON_SPAM)
                )
        );

        // Ingresar el texto de búsqueda y presionar Enter, luego esperar a que cargue la página
        actor.attemptsTo(
                Task.where("{0} ingresa el texto de búsqueda y espera a que cargue la página",
                        Enter.theValue(asunto).into(TXT_SEARCH).thenHit(Keys.ENTER),
                        WaitFor.seconds(5),
                        WaitUntil.the(SELECT_FIRST_EMAIL_1, isVisible()).forNoMoreThan(10).seconds()
                )
        );
*/
        actor.attemptsTo(
                WaitFor.seconds(5),
                ClickElement.on(OutlookPage.TXT_SEARCH,false),
                EnterText.into(OutlookPage.TXT_SEARCH,asunto),
                ClickElement.on(OutlookPage.BTN_SEARCH,false),
                WaitFor.seconds(2),
                SelectFirstEmail.now()
        );


                // Esperar a que aparezcan los resultados y seleccionar el último correo
        actor.attemptsTo(
                WaitFor.seconds(5),
                Task.where("{0} selecciona el último correo",
                        Check.whether(WebElementStateMatchers.isVisible().matches(SELECT_FIRST_EMAIL_1.resolveFor(actor)))
                                .andIfSo(Click.on(SELECT_FIRST_EMAIL_1))
                                .otherwise(
                                        WaitUntil.the(SELECT_FIRST_EMAIL_2, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                                        Check.whether(WebElementStateMatchers.isVisible().matches(SELECT_FIRST_EMAIL_2.resolveFor(actor)))
                                                .andIfSo(Click.on(SELECT_FIRST_EMAIL_2))
                                )
                )
        );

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

        //Ontener el codigo
        String securityCode = LBL_SECURITY_CODE.resolveFor(actor).getText();

        // Guardar el código de seguridad
        actor.remember("securityCode", securityCode);

        //Obtener el driver
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        // Obtener todos los identificadores de ventanas abiertas
        Set<String> windowHandles = driver.getWindowHandles();
        List<String> windowHandlesList = new ArrayList<>(windowHandles);

        // Identificar la primera pestaña
        String firstWindowHandle = windowHandlesList.get(0);

        // Cerrar la segunda pestaña
        driver.close();

        // Cambiar el control de vuelta a la primera pestaña
        driver.switchTo().window(firstWindowHandle);
    }

    // Método estático para facilitar la creación de la tarea
    public static SearchSecurityCode With(String asunto) {
        return new SearchSecurityCode(asunto);
    }
}
