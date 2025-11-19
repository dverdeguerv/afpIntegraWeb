package task;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;import net.serenitybdd.screenplay.Tasks;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SwitchToWindowByTitle implements Task {
    private final String titleFragment;
    private final Duration timeout;

    public SwitchToWindowByTitle(String titleFragment, Duration timeout) {
        this.titleFragment = titleFragment;
        this.timeout = timeout;
    }

    public static SwitchToWindowByTitle containing(String titleFragment) {
        // Timeout por defecto de 10 segundos
        return Tasks.instrumented(SwitchToWindowByTitle.class, titleFragment, Duration.ofSeconds(10));
    }

    public static SwitchToWindowByTitle containing(String titleFragment, Duration timeout) {
        // Permite personalizar el timeout
        return Tasks.instrumented(SwitchToWindowByTitle.class, titleFragment, timeout);
    }

    @Override
    @Step("Cambiar a la ventana cuyo título contiene: {0}")
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        // Espera hasta que exista alguna ventana con el título que contenga el fragmento
        new WebDriverWait(driver, timeout).until(d -> {
            for (String handle : d.getWindowHandles()) {
                d.switchTo().window(handle);
                String title = d.getTitle();
                if (title != null && title.toLowerCase().contains(titleFragment.toLowerCase())) {
                    return true; // condición satisfecha
                }
            }
            return false; // seguir esperando
        });

        // En este punto ya se debería estar en la ventana correcta.
        // Aun así, validamos por seguridad:
        String currentTitle = driver.getTitle();
        if (currentTitle == null || !currentTitle.toLowerCase().contains(titleFragment.toLowerCase())) {
            // Si por alguna razón no quedó en la ventana correcta, intentamos nuevamente el switch de forma determinista
            boolean switched = false;
            for (String handle : driver.getWindowHandles()) {
                driver.switchTo().window(handle);
                if (driver.getTitle() != null &&
                        driver.getTitle().toLowerCase().contains(titleFragment.toLowerCase())) {
                    switched = true;
                    break;
                }
            }
            if (!switched) {
                throw new IllegalStateException(
                        "No se encontró una ventana cuyo título contenga: " + titleFragment +
                                " dentro del tiempo de espera de " + timeout.toSeconds() + "s."
                );
            }
        }
    }
}
