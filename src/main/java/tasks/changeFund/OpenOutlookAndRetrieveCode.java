package tasks.changeFund;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.model.environment.ConfiguredEnvironment;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import ui.DashboardPage;
import ui.LoginOutlookPage;
import ui.OutlookPage;

import java.util.ArrayList;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static ui.OutlookPage.*;

public class OpenOutlookAndRetrieveCode implements Task {

    private final net.thucydides.model.util.EnvironmentVariables environmentVariables;
    private final String email;
    private final String password;
    private final String searchText;

    public OpenOutlookAndRetrieveCode(String email, String password, String searchText) {
        this.environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();
        this.email = email;
        this.password = password;
        this.searchText = searchText;
    }

    @Override
    @Step("{0} abre una nueva pestaña, inicia sesión en Outlook y obtiene el código de seguridad")
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        String originalWindow = driver.getWindowHandle();

        // Abrir una nueva pestaña
        ((JavascriptExecutor) driver).executeScript("window.open()");
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));  // Cambiar a la nueva pestaña

        // Obtener la URL de Outlook desde el archivo de configuración
        String outlookUrl = EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("environments.default.outlook.url");

        if (outlookUrl == null) {
            throw new IllegalArgumentException("URL not found in environment variables: environments.default.outlook.url");
        }

        // Navegar a Outlook
        actor.attemptsTo(Open.url(outlookUrl));

        // Iniciar sesión en Outlook
        actor.attemptsTo(
                Task.where("{0} inicia sesión en Outlook",
                        WaitUntil.the(LoginOutlookPage.INP_EMAIL_USER, WebElementStateMatchers.isClickable())
                                .forNoMoreThan(20).seconds(),
                        Enter.theValue(email).into(LoginOutlookPage.INP_EMAIL_USER),
                        Click.on(LoginOutlookPage.NEXT_BUTTON),
                        WaitUntil.the(LoginOutlookPage.INP_PASSWORD_USER, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                        Enter.theValue(password).into(LoginOutlookPage.INP_PASSWORD_USER),
                        Click.on(LoginOutlookPage.NEXT_BUTTON),
                        WaitUntil.the(LoginOutlookPage.BTN_YES_NOT_OPTION.of("Sí"), WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                        Click.on(LoginOutlookPage.BTN_YES_NOT_OPTION.of("Sí"))
                )
        );

        try {
            Thread.sleep(10000); // Espera fija de 10 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        actor.attemptsTo(
                Click.on(OutlookPage.ACCOUNT_1)
        );

        actor.attemptsTo(
                WaitUntil.the(OutlookPage.ACCOUNT_1, WebElementStateMatchers.isPresent())
                        .forNoMoreThan(10).seconds(),
                Check.whether(OutlookPage.ACCOUNT_1.resolveFor(actor).isPresent())
                        .andIfSo(
                                WaitUntil.the(OutlookPage.ACCOUNT_1, WebElementStateMatchers.isClickable())
                                        .forNoMoreThan(10).seconds(),
                                Click.on(OutlookPage.ACCOUNT_1)
                        )
        );

        // Ingresar el texto de búsqueda y presionar Enter, luego esperar a que cargue la página
        actor.attemptsTo(
                Task.where("{0} ingresa el texto de búsqueda y espera a que cargue la página",
                        WaitUntil.the(TXT_SEARCH, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds(),
                        Enter.theValue(searchText).into(TXT_SEARCH).thenHit(Keys.ENTER),
                        WaitUntil.the(SELECT_FIRST_EMAIL_1, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds()
                )
        );

        // Esperar a que aparezcan los resultados y seleccionar el último correo
        actor.attemptsTo(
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

        // Esperar a que el elemento LBL_SECURITY_CODE sea visible y obtener el texto
        actor.attemptsTo(
                WaitUntil.the(LBL_SECURITY_CODE, WebElementStateMatchers.isVisible()).forNoMoreThan(30).seconds()
        );

        String securityCode = LBL_SECURITY_CODE.resolveFor(actor).getText();

        // Regresar a la pestaña original
        driver.close();
        driver.switchTo().window(tabs.get(0));

        // Guardar el código de seguridad en el portador
        actor.remember("securityCode", securityCode);
    }

    public static OpenOutlookAndRetrieveCode withCredentials(String email, String password, String searchText) {
        return instrumented(OpenOutlookAndRetrieveCode.class, email, password, searchText);
    }
}