package tasks.changeFund;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import javax.swing.*;
import java.util.ArrayList;

public class OpenOutlookAndRetrieveCode implements Task {

    private String outlookUrl;

    public OpenOutlookAndRetrieveCode(String outlookUrl) {
        this.outlookUrl = outlookUrl;
    }

    @Override
    @Step("{0} abre una nueva pestaña y obtiene el código de seguridad")
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        String originalWindow = driver.getWindowHandle();

        // Abrir una nueva pestaña
        ((JavascriptExecutor) driver).executeScript("window.open()");
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));  // Cambiar a la nueva pestaña

        // Navegar a Outlook
        // Navegar a Outlook
        actor.attemptsTo(Open.url(outlookUrl));

        // Aquí deberás añadir los pasos para iniciar sesión y obtener el código de seguridad manualmente
        String securityCode = JOptionPane.showInputDialog(null, "Por favor, ingresa el código de seguridad:");
        // Regresar a la pestaña original
        driver.close();
        driver.switchTo().window(tabs.get(0));

        // Guardar el código de seguridad en el portador
        actor.remember("securityCode", securityCode);
    }

    public static OpenOutlookAndRetrieveCode from(String outlookUrl) {
        return new OpenOutlookAndRetrieveCode(outlookUrl);
    }
}

