package tasks.outlook;


import net.serenitybdd.model.environment.ConfiguredEnvironment;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import tasks.common.ClickElement;
import ui.LoginOutlookPage;

import java.util.ArrayList;

public class LoginOutlook implements Task {

    private final net.thucydides.model.util.EnvironmentVariables environmentVariables;
    private final String email;
    private final String password;

    public LoginOutlook(String email, String password) {
        this.environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();
        this.email = email;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        // Abrir una nueva pestaña
        ((JavascriptExecutor) driver).executeScript("window.open()");
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        // Obtener la URL de Outlook desde el archivo de configuración serenity.conf
        String outlookUrl = EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("environments.default.outlook.url");

        if (outlookUrl == null) {
            throw new IllegalArgumentException("URL not found in environment variables: environments.default.outlook.url");
        }

        // Navegar a Outlook
        actor.attemptsTo(Open.url(outlookUrl));


        // Esperar a que la página cargue completamente
        actor.attemptsTo(
                WaitUntil.the(LoginOutlookPage.INP_EMAIL_USER, WebElementStateMatchers.isVisible()).forNoMoreThan(30).seconds()
        );


        // Iniciar sesión en Outlook
        actor.attemptsTo(
                Task.where("{0} inicia sesión en Outlook",
                        Enter.theValue(email).into(LoginOutlookPage.INP_EMAIL_USER),
                        Click.on(LoginOutlookPage.NEXT_BUTTON),
                        WaitUntil.the(LoginOutlookPage.INP_PASSWORD_USER, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                        Enter.theValue(password).into(LoginOutlookPage.INP_PASSWORD_USER),
                        Click.on(LoginOutlookPage.NEXT_BUTTON),
                        WaitUntil.the(LoginOutlookPage.BTN_YES_NOT_OPTION.of("Sí"), WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                        Click.on(LoginOutlookPage.BTN_YES_NOT_OPTION.of("Sí"))
                )
        );
    }

    // Método estático para facilitar la creación de la tarea
    public static LoginOutlook login(String usuario, String clave) {
        return new LoginOutlook(usuario, clave);
    }
}