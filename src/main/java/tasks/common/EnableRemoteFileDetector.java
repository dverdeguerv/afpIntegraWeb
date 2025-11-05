package tasks.common;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;

public class EnableRemoteFileDetector implements Task {
    @Override

    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        // Solo si es un RemoteWebDriver "puro" (Grid), no un ChromeDriver/EdgeDriver local
        if (driver.getClass().getName().equals("org.openqa.selenium.remote.RemoteWebDriver")) {
            try {
                ((RemoteWebDriver) driver).setFileDetector(new LocalFileDetector());
                System.out.println("[UPLOAD] LocalFileDetector habilitado (remoto).");
            } catch (WebDriverException e) {
                // En caso de que el proveedor remoto no lo soporte
                System.out.println("[UPLOAD] No se pudo habilitar LocalFileDetector: " + e.getMessage());
            }
        } else {
            System.out.println("[UPLOAD] Driver local, no se habilita LocalFileDetector: " + driver.getClass().getName());
        }
    }
}
