package tasks.resetPassword;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.model.environment.ConfiguredEnvironment;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.Switch;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenUrlOutlook implements Task {

    private final String url;
    private final EnvironmentVariables environmentVariables;

    public OpenUrlOutlook(String url) {
        this.url = url;
        this.environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();
    }

    public static Task loginOutlook() {
        String url = "outlook.url";
        return instrumented(OpenUrlOutlook.class, url);
    }

    @Override
    @Step("{0} Inicia la página #url")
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


//        String targetUrl = EnvironmentSpecificConfiguration.from(environmentVariables).getProperty(url);
//
//        if (targetUrl == null) {
//            throw new IllegalArgumentException("URL not found in environment variables: " + url);
//        } else {
//            actor.attemptsTo(
//                    Switch.toNewWindow(),
//                    Open.url(targetUrl));
//        }
    }
}
