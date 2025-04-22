package tasks.common;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ClickElementJs implements Task {
    private final Target target;

    public ClickElementJs(Target target) {
        this.target = target;
    }

    public static ClickElementJs on(Target target) {
        return instrumented(ClickElementJs.class, target);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = net.serenitybdd.screenplay.abilities.BrowseTheWeb.as(actor).getDriver();
        WebElement element = target.resolveFor(actor);

        // Usar JavaScript para hacer clic en el elemento
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
}
