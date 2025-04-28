package tasks.common;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.annotations.Subject;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;

@Subject("Navigate to a specific URL and wait for the page to load")
public class NavigateToUrl implements Task {
    private final String url;

    public NavigateToUrl(String url) {
        this.url = url;
    }

    public static NavigateToUrl to(String url) {
        return instrumented(NavigateToUrl.class, url);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Navegar a la URL
        actor.attemptsTo(Open.url(url));

        // Obtener el WebDriver del actor
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        // Esperar a que el estado del documento sea 'complete'
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Tiempo máximo de espera: 10 segundos
        wait.until((ExpectedCondition<Boolean>) wd ->
                ((JavascriptExecutor) wd).executeScript("return document.readyState").equals("complete"));
    }
}