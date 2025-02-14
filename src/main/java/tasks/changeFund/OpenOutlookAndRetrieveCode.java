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
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import ui.LoginOutlookPage;

import javax.swing.*;
import java.util.ArrayList;

public class OpenOutlookAndRetrieveCode implements Task {

    private final net.thucydides.model.util.EnvironmentVariables environmentVariables;
    private final String email;
    private final String password;

    public OpenOutlookAndRetrieveCode(String email, String password) {
        this.environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();
        this.email = email;
        this.password = password;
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
                Enter.theValue(email).into(LoginOutlookPage.INP_EMAIL_USER),
                Click.on(LoginOutlookPage.NEXT_BUTTON),
                WaitUntil.the(LoginOutlookPage.INP_PASSWORD_USER, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(password).into(LoginOutlookPage.INP_PASSWORD_USER),
                Click.on(LoginOutlookPage.NEXT_BUTTON),
                WaitUntil.the(LoginOutlookPage.BTN_YES_NOT_OPTION.of("Sí"), WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Click.on(LoginOutlookPage.BTN_YES_NOT_OPTION.of("Sí"))
        );

        // Aquí deberás añadir los pasos para navegar a la bandeja de entrada y obtener el código de seguridad manualmente
        String securityCode = JOptionPane.showInputDialog(null, "Por favor, ingresa el código de seguridad:");

        // Regresar a la pestaña original
        driver.close();
        driver.switchTo().window(tabs.get(0));

        // Guardar el código de seguridad en el portador
        actor.remember("securityCode", securityCode);
    }

    public static OpenOutlookAndRetrieveCode withCredentials(String email, String password) {
        return new OpenOutlookAndRetrieveCode(email, password);
    }
}
